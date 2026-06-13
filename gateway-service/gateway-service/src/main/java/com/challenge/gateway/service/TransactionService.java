package com.challenge.gateway.service;

import org.springframework.data.domain.Page;

import com.challenge.gateway.dto.request.TransactionRequest;
import com.challenge.gateway.dto.response.TransactionDetailResponse;
import com.challenge.gateway.dto.response.TransactionResponse;

public interface TransactionService {

    TransactionResponse create(TransactionRequest request);

    Page<TransactionDetailResponse> findAll(
            int page,
            int size,
            String sortBy,
            String direction
    );
}