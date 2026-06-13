package com.challenge.gateway.service.impl;

import org.springframework.stereotype.Service;

import com.challenge.gateway.client.ProcessorFeignClient;
import com.challenge.gateway.dto.request.LoginRequest;
import com.challenge.gateway.dto.response.LoginResponse;
import com.challenge.gateway.service.AuthService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl
        implements AuthService {

    private final ProcessorFeignClient processorFeignClient;

    @Override
    public LoginResponse login(
            LoginRequest request) {

        return processorFeignClient.validateUser(
                request
        );
    }
}