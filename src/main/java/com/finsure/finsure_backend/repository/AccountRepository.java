package com.finsure.finsure_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.finsure.finsure_backend.model.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account, Integer> {
    
    // 1. Fetch all accounts owned by a specific user (Personal view)
    List<Account> findByUserId(Integer userId);

    // 2. THE FINAL FIX: Simpler method name that avoids PartTree errors.
    // It finds accounts by Household ID and where the User foreign key is not set (NULL).
    List<Account> findByHouseholdIdAndUserIsNull(Integer householdId);
}