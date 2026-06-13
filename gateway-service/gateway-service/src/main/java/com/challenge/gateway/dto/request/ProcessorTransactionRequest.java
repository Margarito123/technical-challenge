package com.challenge.gateway.dto.request;

import java.math.BigDecimal;

public record ProcessorTransactionRequest(
        String operacion,
        BigDecimal importe,
        String cliente,
        String secreto
) {
}