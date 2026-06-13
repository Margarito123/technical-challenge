package com.challenge.processor.dto.response;


public record LoginResponse(
        boolean valid,
        String message
) {
}