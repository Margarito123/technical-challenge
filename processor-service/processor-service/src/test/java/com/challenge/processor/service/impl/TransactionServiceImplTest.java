package com.challenge.processor.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.challenge.processor.dto.request.CreateTransactionRequest;
import com.challenge.processor.dto.response.TransactionResponse;
import com.challenge.processor.entity.TransactionEntity;
import com.challenge.processor.mapper.TransactionMapper;
import com.challenge.processor.repository.TransactionRepository;

@ExtendWith(MockitoExtension.class)
class TransactionServiceImplTest {

    @Mock
    private TransactionRepository repository;

    @Mock
    private TransactionMapper mapper;

    @InjectMocks
    private TransactionServiceImpl service;

    @Test
    void create_shouldSaveTransactionAndReturnResponse() {

        CreateTransactionRequest request =
                new CreateTransactionRequest(
                        "venta",
                        new BigDecimal("100.00"),
                        "Angel",
                        "secreto"
                );

        TransactionEntity entity =
                TransactionEntity.builder()
                        .operacion("venta")
                        .importe(new BigDecimal("100.00"))
                        .cliente("Angel")
                        .secreto("secreto")
                        .build();

        TransactionEntity saved =
                TransactionEntity.builder()
                        .id(1L)
                        .operacion("venta")
                        .importe(new BigDecimal("100.00"))
                        .cliente("Angel")
                        .secreto("secreto")
                        .referencia("123456")
                        .estatus("Aprobada")
                        .build();

        when(mapper.toEntity(request)).thenReturn(entity);
        when(repository.save(any(TransactionEntity.class))).thenReturn(saved);

        TransactionResponse response = service.create(request);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Aprobada", response.estatus());
        assertEquals("123456", response.referencia());
        assertEquals("venta", response.operacion());

        verify(repository).save(any(TransactionEntity.class));
    }
}