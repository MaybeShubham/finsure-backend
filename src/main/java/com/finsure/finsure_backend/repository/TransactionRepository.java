package com.finsure.finsure_backend.repository;

import com.finsure.finsure_backend.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Integer> {
    
    // Custom query to fetch all transactions linked to a specific Account
    List<Transaction> findAllByAccountAccountId(Integer accountId);
}
