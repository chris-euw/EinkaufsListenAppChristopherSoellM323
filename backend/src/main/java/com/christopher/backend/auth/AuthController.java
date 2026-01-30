package com.christopher.backend.auth;

import com.christopher.backend.auth.dto.LoginRequest;
import com.christopher.backend.auth.dto.LoginResponse;
import com.christopher.backend.auth.dto.RegisterRequest;
import com.christopher.backend.error.BadRequestException;
import com.christopher.backend.error.ConflictException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        // IllegalArgumentException → GlobalExceptionHandler → 400
        String token = authService.login(request);
        return new LoginResponse(token);
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody RegisterRequest request) {
        try {
            authService.register(request);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (IllegalArgumentException ex) {
            if (ex.getMessage() != null && ex.getMessage().toLowerCase().contains("exists")) {
                throw new ConflictException(ex.getMessage());
            }
            throw new BadRequestException(ex.getMessage());
        }
    }
}