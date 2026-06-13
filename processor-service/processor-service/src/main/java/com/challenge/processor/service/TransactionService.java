package com.challenge.processor.service;

import org.springframework.data.domain.Page;

import com.challenge.processor.dto.request.CancelTransactionRequest;
import com.challenge.processor.dto.request.CreateTransactionRequest;
import com.challenge.processor.dto.response.TransactionDetailResponse;
import com.challenge.processor.dto.response.TransactionResponse;

public interface TransactionService {

    TransactionResponse create(
            CreateTransactionRequest request
    );

    void cancel(
            CancelTransactionRequest request
    );

    Page<TransactionDetailResponse> findAll(
            int page,
            int size,
            String sortBy,
            String direction
    );
}