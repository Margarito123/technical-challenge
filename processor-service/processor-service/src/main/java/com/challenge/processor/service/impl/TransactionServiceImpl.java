package com.challenge.processor.service.impl;

import java.security.SecureRandom;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.challenge.processor.dto.request.CancelTransactionRequest;
import com.challenge.processor.dto.request.CreateTransactionRequest;
import com.challenge.processor.dto.response.TransactionDetailResponse;
import com.challenge.processor.dto.response.TransactionResponse;
import com.challenge.processor.entity.TransactionEntity;
import com.challenge.processor.mapper.TransactionMapper;
import com.challenge.processor.repository.TransactionRepository;
import com.challenge.processor.service.TransactionService;
import com.challenge.processor.util.TransactionConstants;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl
        implements TransactionService {

    private final TransactionRepository repository;
    private final TransactionMapper mapper;

    @Override
    public TransactionResponse create(
            CreateTransactionRequest request) {

        TransactionEntity entity =
                mapper.toEntity(request);

        entity.setReferencia(generateReference());
        entity.setEstatus(TransactionConstants.APROBADA);

        TransactionEntity saved =
                repository.save(entity);

        return new TransactionResponse(
                saved.getId(),
                saved.getEstatus(),
                saved.getReferencia(),
                saved.getOperacion()
        );
    }

    @Override
    public void cancel(CancelTransactionRequest request) {

        int updated = repository.cancelTransaction(
                request.id(),
                request.referencia()
        );

        if (updated == 0) {
            throw new IllegalArgumentException(
                    "No existe una transacción con el id y referencia proporcionados"
            );
        }
    }

    @Override
    public Page<TransactionDetailResponse> findAll(
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable =
                PageRequest.of(page, size, sort);

        return repository
        .findAll(pageable)
        .map(mapper::toResponse);
    }

    private String generateReference() {

        return String.format(
                "%06d",
                new SecureRandom().nextInt(1_000_000)
        );
    }
}