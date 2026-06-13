package com.challenge.gateway.service;

import com.challenge.gateway.dto.request.LoginRequest;
import com.challenge.gateway.dto.response.LoginResponse;

public interface AuthService {

    LoginResponse login(
            LoginRequest request
    );
}