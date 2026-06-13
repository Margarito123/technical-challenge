package com.challenge.processor.dto.request;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(

        @NotBlank(message = "El usuario es obligatorio")
        String username,

        @NotBlank(message = "El password es obligatorio")
        String password
) {
}