package com.pocketbank.repository;

import com.pocketbank.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByAccountNumber(String accountNumber);
    java.util.List<Account> findByOwnerNameContainingIgnoreCase(String name);
}
