package com.challenge.processor.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.challenge.processor.dto.request.LoginRequest;
import com.challenge.processor.dto.response.LoginResponse;
import com.challenge.processor.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/validate")
    public ResponseEntity<LoginResponse> validate(
            @RequestBody @Valid LoginRequest request) {

        return ResponseEntity.ok(
                userService.validate(request)
        );
    }
}