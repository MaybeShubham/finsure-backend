package com.finsure.finsure_backend.service;

import java.util.List;
import java.util.stream.Collectors; 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finsure.finsure_backend.dto.TransactionRequest;
import com.finsure.finsure_backend.dto.TransactionResponse;
import com.finsure.finsure_backend.model.Account;
import com.finsure.finsure_backend.model.Transaction;
import com.finsure.finsure_backend.model.User;
import com.finsure.finsure_backend.repository.AccountRepository;
import com.finsure.finsure_backend.repository.TransactionRepository;
import com.finsure.finsure_backend.repository.UserRepository;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountRepository accountRepository;
    
    @Autowired
    private UserRepository userRepository;

    // --- C: CREATE ---
    public TransactionResponse createTransaction(TransactionRequest request) {
        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found with ID: " + request.getAccountId()));

        Transaction newTransaction = new Transaction();
        newTransaction.setAccount(account);
        newTransaction.setAmount(request.getAmount());
        newTransaction.setDate(request.getDate());
        newTransaction.setDescription(request.getDescription());
        newTransaction.setCategory(request.getCategory());

        Transaction savedTransaction = transactionRepository.save(newTransaction);
        return mapToResponse(savedTransaction);
    }
    
    // --- R: READ (By User/View) ---
    public List<TransactionResponse> getTransactionsByView(Integer userId, String viewType) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        List<Account> accounts;
        Integer householdId = user.getHousehold().getHouseholdId();
        
        if ("personal".equalsIgnoreCase(viewType)) {
            accounts = accountRepository.findByUserId(userId); 
        } else if ("shared".equalsIgnoreCase(viewType)) {
            // CRITICAL FIX: Using the simplified method name
            accounts = accountRepository.findByHouseholdIdAndUserIsNull(householdId); 
        } else {
            throw new IllegalArgumentException("Invalid view type.");
        }
        
        // Fetch transactions for all these accounts and flatten the list
        return accounts.stream()
            // FlatMap handles the list of lists returned by findAllByAccountAccountId
            .flatMap(acc -> transactionRepository.findAllByAccountAccountId(acc.getAccountId()).stream())
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    // --- U: UPDATE ---
    public TransactionResponse updateTransaction(Integer txId, TransactionRequest request) {
        Transaction existingTx = transactionRepository.findById(txId)
                .orElseThrow(() -> new RuntimeException("Transaction not found with ID: " + txId));

        if (request.getAmount() != null) existingTx.setAmount(request.getAmount());
        if (request.getDescription() != null) existingTx.setDescription(request.getDescription());
        if (request.getCategory() != null) existingTx.setCategory(request.getCategory());

        Transaction updatedTx = transactionRepository.save(existingTx);
        return mapToResponse(updatedTx);
    }

    // --- D: DELETE ---
    public void deleteTransaction(Integer txId) {
        if (!transactionRepository.existsById(txId)) {
            throw new RuntimeException("Transaction not found with ID: " + txId);
        }
        transactionRepository.deleteById(txId);
    }

    // Helper method to convert Entity to DTO
    private TransactionResponse mapToResponse(Transaction tx) {
        return new TransactionResponse(
            tx.getTransactionId(),
            tx.getAccount().getAccountId(),
            tx.getAmount(),
            tx.getDate(),
            tx.getDescription(),
            tx.getCategory()
        );
    }
}