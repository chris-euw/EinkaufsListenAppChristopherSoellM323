package com.christopher.backend.auth;

import com.christopher.backend.auth.dto.LoginRequest;
import com.christopher.backend.jwt.JwtService;
import com.christopher.backend.user.AppUserService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AppUserService userService;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public AuthService(AppUserService userService, PasswordEncoder encoder, JwtService jwtService) {
        this.userService = userService;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    public String login(LoginRequest request) {
        UserDetails user = userService.loadUserByUsername(request.getUsername());

        if (!encoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtService.generateToken(user.getUsername());
    }
}
