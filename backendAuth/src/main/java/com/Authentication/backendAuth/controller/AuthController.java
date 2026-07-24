package com.Authentication.backendAuth.controller;


import com.Authentication.backendAuth.dto.AuthResponse;
import com.Authentication.backendAuth.dto.LoginRequest;
import com.Authentication.backendAuth.dto.RegisterRequest;
import com.Authentication.backendAuth.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")

public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequest request) {

        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request) {

        return authService.login(request);
    }
}