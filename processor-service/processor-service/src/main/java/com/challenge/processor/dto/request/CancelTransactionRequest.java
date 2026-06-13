package com.challenge.processor.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CancelTransactionRequest(

        @NotNull(message = "El id es obligatorio")
        Long id,

        @NotBlank(message = "La referencia es obligatoria")
        @Pattern(regexp = "^\\d{6}$", message = "La referencia debe tener 6 dígitos")
        String referencia,

        @NotBlank(message = "El estatus es obligatorio")
        @Pattern(regexp = "^(cancelar|Cancelar|CANCELAR)$", message = "El estatus permitido es cancelar")
        String estatus
) {
}