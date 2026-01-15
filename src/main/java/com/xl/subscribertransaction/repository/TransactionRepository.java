package com.xl.subscribertransaction.repository;

import com.xl.subscribertransaction.dto.MonthlyTransactionResponse;
import com.xl.subscribertransaction.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TransactionRepository
        extends JpaRepository<TransactionEntity, Long> {

    @Query("""
        SELECT 
            DATE_FORMAT(t.transactionDate, '%Y-%m') AS month,
            SUM(t.amount) AS totalAmount,
            COUNT(t) AS totalTransaction
        FROM TransactionEntity t
        WHERE t.msisdn = :msisdn
        GROUP BY month
    """)
    List<MonthlyTransactionResponse> findMonthlySummary(
            @Param("msisdn") String msisdn
    );
}

