package com.example.SalaryDistribution.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PayoutRequest {
    private BigDecimal amount;
    private String description;
    private LocalDate paymentDate;

    // Getters and Setters
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }
}
