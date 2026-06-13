package com.challenge.gateway.service.impl;


import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.challenge.gateway.client.ProcessorFeignClient;
import com.challenge.gateway.dto.request.ProcessorTransactionRequest;
import com.challenge.gateway.dto.request.TransactionRequest;
import com.challenge.gateway.dto.response.TransactionDetailResponse;
import com.challenge.gateway.dto.response.TransactionResponse;
import com.challenge.gateway.service.TransactionService;
import com.challenge.gateway.util.AesUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final ProcessorFeignClient processorFeignClient;
    private final AesUtil aesUtil;

    @Override
    public TransactionResponse create(TransactionRequest request) {

        String decryptedSecret = aesUtil.decrypt(request.secreto());

        ProcessorTransactionRequest processorRequest =
                new ProcessorTransactionRequest(
                        request.operacion(),
                        new BigDecimal(request.importe()),
                        request.cliente(),
                        decryptedSecret
                );

        return processorFeignClient.createTransaction(processorRequest);
    }
    
    @Override
    public Page<TransactionDetailResponse> findAll(
            int page,
            int size,
            String sortBy,
            String direction) {

        return processorFeignClient.findAllTransactions(
                page,
                size,
                sortBy,
                direction
        );
    }
}
