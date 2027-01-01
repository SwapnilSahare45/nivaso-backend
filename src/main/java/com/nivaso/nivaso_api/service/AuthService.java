package com.nivaso.nivaso_api.service;

import com.nivaso.nivaso_api.dto.AuthResponse;
import com.nivaso.nivaso_api.dto.LoginRequest;
import com.nivaso.nivaso_api.dto.RegisterRequest;
import com.nivaso.nivaso_api.entity.User;
import com.nivaso.nivaso_api.enums.Role;
import com.nivaso.nivaso_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    @Transactional
    public AuthResponse register(RegisterRequest req) {
        String normalizedEmail = req.getEmail().trim().toLowerCase();

        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalArgumentException("Email is already registered");
        }

        User user = User.builder()
                .fullName(req.getFullName().trim())
                .email(normalizedEmail)
                .password(req.getPassword()) // TODO: Replace with encoded password
                .gender(req.getGender())
                .role(Role.USER)
                .build();

        User saved = userRepository.save(user);

        return AuthResponse.builder()
                .userId(saved.getId())
                .fullName(saved.getFullName())
                .email(saved.getEmail())
                .gender(saved.getGender())
                .role(saved.getRole())
                .token("dev-token-" + saved.getId()) // TODO: Replace with jwt token
                .message("Registration successful")
                .build();
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest req) {
        String normalizedEmail = req.getEmail().trim().toLowerCase();

        User user = userRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        // TODO: Replace with password encoder matcher condition
        if (!Objects.equals(req.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        return AuthResponse.builder()
                .userId(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .gender(user.getGender())
                .role(user.getRole())
                .token("dev-token-" + user.getId()) // TODO: Replace with jwt token
                .message("Login successful")
                .build();
    }

}
