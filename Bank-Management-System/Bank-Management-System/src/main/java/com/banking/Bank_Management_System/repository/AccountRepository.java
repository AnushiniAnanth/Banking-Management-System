package com.banking.Bank_Management_System.repository;

import com.banking.Bank_Management_System.entity.Account;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

/**
 * MongoDB Repository for Account operations
 */
@Repository
public interface AccountRepository extends MongoRepository<Account, String> {

    /**
     * Find account by account number
     */
    Optional<Account> findByAccountNumber(String accountNumber);

    /**
     * Check if account number exists
     */
    boolean existsByAccountNumber(String accountNumber);

    /**
     * Find accounts by status
     */
    List<Account> findByAccountStatus(String accountStatus);

    /**
     * Find accounts by account holder name
     */
    List<Account> findByAccountHolderName(String accountHolderName);

    /**
     * Find accounts with balance greater than specified amount
     */
    List<Account> findByBalanceGreaterThan(Double balance);


}