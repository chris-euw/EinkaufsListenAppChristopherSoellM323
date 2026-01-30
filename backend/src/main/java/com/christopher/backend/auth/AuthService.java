package com.christopher.backend.auth;

import com.christopher.backend.auth.dto.LoginRequest;
import com.christopher.backend.auth.dto.RegisterRequest;
import com.christopher.backend.jwt.JwtService;
import com.christopher.backend.user.AppUser;
import com.christopher.backend.user.AppUserRepository;
import com.christopher.backend.user.AppUserService;
import com.christopher.backend.user.Role;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AppUserService userService;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;
    private final AppUserRepository userRepo;

    public AuthService(AppUserService userService, PasswordEncoder encoder, JwtService jwtService, AppUserRepository userRepo) {
        this.userService = userService;
        this.encoder = encoder;
        this.jwtService = jwtService;
        this.userRepo = userRepo;
    }

    public String login(LoginRequest request) {
        UserDetails user = userService.loadUserByUsername(request.getUsername());

        if (!encoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        return jwtService.generateToken(user.getUsername());
    }
    public void register(RegisterRequest request) {
        if (userRepo.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }

        AppUser user = new AppUser(
                request.getUsername(),
                encoder.encode(request.getPassword()),
                Role.USER
        );

        userRepo.save(user);
    }
}

