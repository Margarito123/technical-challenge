package com.challenge.processor.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.challenge.processor.dto.request.CancelTransactionRequest;
import com.challenge.processor.dto.request.CreateTransactionRequest;
import com.challenge.processor.dto.response.TransactionResponse;
import com.challenge.processor.service.TransactionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionResponse> create(
            @RequestBody @Valid CreateTransactionRequest request) {

        TransactionResponse response =
                transactionService.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<?> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        return ResponseEntity.ok(
                transactionService.findAll(
                        page,
                        size,
                        sortBy,
                        direction
                )
        );
    }

    @PatchMapping("/cancel")
    public ResponseEntity<Void> cancel(
            @RequestBody @Valid CancelTransactionRequest request) {

        transactionService.cancel(request);

        return ResponseEntity.noContent().build();
    }
}