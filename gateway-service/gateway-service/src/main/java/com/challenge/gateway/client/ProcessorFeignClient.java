package com.challenge.gateway.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.challenge.gateway.dto.request.LoginRequest;
import com.challenge.gateway.dto.request.ProcessorTransactionRequest;
import com.challenge.gateway.dto.response.LoginResponse;
import com.challenge.gateway.dto.response.TransactionDetailResponse;
import com.challenge.gateway.dto.response.TransactionResponse;

@FeignClient(
        name = "processor-service",
        url = "${processor.service.url}"
)
public interface ProcessorFeignClient {

    @PostMapping("/api/v1/transactions")
    TransactionResponse createTransaction(
            @RequestBody ProcessorTransactionRequest request
    );

    @PostMapping("/api/v1/users/validate")
    LoginResponse validateUser(
            @RequestBody LoginRequest request
    );

    @GetMapping("/api/v1/transactions")
    Page<TransactionDetailResponse> findAllTransactions(
            @RequestParam("page") int page,
            @RequestParam("size") int size,
            @RequestParam("sortBy") String sortBy,
            @RequestParam("direction") String direction
    );
}