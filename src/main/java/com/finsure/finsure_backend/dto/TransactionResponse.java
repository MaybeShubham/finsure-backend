package com.finsure.finsure_backend.dto; // <-- FINAL CORRECT PACKAGE

import java.math.BigDecimal;
import java.sql.Date;

public class TransactionResponse {
    private Integer id;
    private Integer accountId;
    private BigDecimal amount;
    private Date date;
    private String description;
    private String category;

    public TransactionResponse(Integer id, Integer accountId, BigDecimal amount, Date date, String description, String category) {
        this.id = id;
        this.accountId = accountId;
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.category = category;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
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