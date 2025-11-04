package com.finsure.finsure_backend.controller;

import java.util.List; // <-- CORRECTED

import org.springframework.beans.factory.annotation.Autowired; // <-- CORRECTED
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.finsure.finsure_backend.dto.TransactionRequest;
import com.finsure.finsure_backend.dto.TransactionResponse;
import com.finsure.finsure_backend.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // --- C: CREATE ENDPOINT ---
    @PostMapping("/create")
    public ResponseEntity<TransactionResponse> createTransaction(@RequestBody TransactionRequest request) {
        try {
            TransactionResponse response = transactionService.createTransaction(request);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // --- R: READ ENDPOINT ---
    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getTransactions(
        @RequestParam Integer userId,
        @RequestParam String viewType
    ) {
        try {
            List<TransactionResponse> response = transactionService.getTransactionsByView(userId, viewType);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (RuntimeException e) {
             return new ResponseEntity(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // --- U: UPDATE ENDPOINT ---
    @PutMapping("/{txId}")
    public ResponseEntity<TransactionResponse> updateTransaction(
        @PathVariable Integer txId,
        @RequestBody TransactionRequest request
    ) {
        try {
            TransactionResponse response = transactionService.updateTransaction(txId, request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // --- D: DELETE ENDPOINT ---
    @DeleteMapping("/{txId}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Integer txId) {
        try {
            transactionService.deleteTransaction(txId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}