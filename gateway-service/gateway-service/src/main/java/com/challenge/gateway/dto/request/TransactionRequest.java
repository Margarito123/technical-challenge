package com.challenge.gateway.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record TransactionRequest(

        @NotBlank(message = "La operación es obligatoria")
        @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$", message = "La operación solo debe contener letras")
        String operacion,

        @NotBlank(message = "El importe es obligatorio")
        @Pattern(regexp = "^\\d+(\\.\\d{1,2})?$", message = "El importe debe tener formato moneda")
        String importe,

        @NotBlank(message = "El cliente es obligatorio")
        @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$", message = "El cliente solo debe contener letras")
        String cliente,

        @NotBlank(message = "El secreto es obligatorio")
        String secreto
) {
}