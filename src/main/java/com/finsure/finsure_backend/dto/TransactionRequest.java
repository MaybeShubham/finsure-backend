package com.finsure.finsure_backend.dto; // <-- FINAL CORRECT PACKAGE

import java.math.BigDecimal;
import java.sql.Date;

public class TransactionRequest {
    private Integer accountId; 
    private BigDecimal amount;
    private Date date;
    private String description;
    private String category;

    public Integer getAccountId() { return accountId; }
    public void setAccountId(Integer accountId) { this.accountId = accountId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}