package com.challenge.gateway.dto.response;

public record LoginResponse(
        boolean valid,
        String message
) {}