package com.challenge.processor.mapper;

import org.mapstruct.Mapper;

import com.challenge.processor.dto.request.CreateTransactionRequest;
import com.challenge.processor.dto.response.TransactionDetailResponse;
import com.challenge.processor.entity.TransactionEntity;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    TransactionEntity toEntity(
            CreateTransactionRequest request
    );

    TransactionDetailResponse toResponse(
            TransactionEntity entity
    );
}