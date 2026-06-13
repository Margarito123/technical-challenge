package com.challenge.gateway.dto.response;


public record TransactionResponse(
        Long id,
        String estatus,
        String referencia,
        String operacion
) {
}