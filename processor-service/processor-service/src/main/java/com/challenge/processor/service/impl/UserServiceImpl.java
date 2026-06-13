package com.challenge.processor.service.impl;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.challenge.processor.dto.request.LoginRequest;
import com.challenge.processor.dto.response.LoginResponse;
import com.challenge.processor.entity.UserEntity;
import com.challenge.processor.repository.UserRepository;
import com.challenge.processor.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    @Override
    public LoginResponse validate(LoginRequest request) {

        UserEntity user = userRepository.findByUsername(request.username())
                .orElse(null);

        if (user == null) {
            return new LoginResponse(
                    false,
                    "Usuario o password incorrectos"
            );
        }

        boolean matches = passwordEncoder.matches(
                request.password(),
                user.getPassword()
        );

        if (!matches) {
            return new LoginResponse(
                    false,
                    "Usuario o password incorrectos"
            );
        }

        return new LoginResponse(
                true,
                "Login correcto"
        );
    }
}