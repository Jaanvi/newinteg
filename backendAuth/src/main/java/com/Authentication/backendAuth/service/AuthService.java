package com.Authentication.backendAuth.service;

import com.Authentication.backendAuth.dto.AuthResponse;
import com.Authentication.backendAuth.dto.LoginRequest;
import com.Authentication.backendAuth.dto.RegisterRequest;
import com.Authentication.backendAuth.entity.User;
import com.Authentication.backendAuth.repository.UserRepository;
import com.Authentication.backendAuth.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private JwtUtil jwtUtil = new JwtUtil();

    public String register(RegisterRequest request) {

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        userRepository.save(user);

        return "User Registered Successfully";
    }

    public AuthResponse login(LoginRequest request) {

        User user =
                userRepository.findByEmail(request.getEmail())
                        .orElseThrow();

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new RuntimeException("Invalid Password");
        }

        String token =
                jwtUtil.generateToken(user.getEmail());

        return new AuthResponse(
                "Login Successful",
                token
        );
    }
}