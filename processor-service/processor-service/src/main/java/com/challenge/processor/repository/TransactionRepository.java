package com.challenge.processor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.challenge.processor.entity.TransactionEntity;

public interface TransactionRepository
        extends JpaRepository<TransactionEntity, Long> {

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Transactional
    @Query("""
           UPDATE TransactionEntity t
              SET t.estatus = 'Cancelada'
            WHERE t.id = :id
              AND t.referencia = :referencia
           """)
    int cancelTransaction(
            @Param("id") Long id,
            @Param("referencia") String referencia
    );
}