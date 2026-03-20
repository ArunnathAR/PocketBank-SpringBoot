package com.pocketbank.repository;

import com.pocketbank.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByAccountNumberOrderByTransactionTimeDesc(
            String accountNumber);

    List<Transaction> findByAccountNumberAndType(
            String accountNumber,
            String type);
}