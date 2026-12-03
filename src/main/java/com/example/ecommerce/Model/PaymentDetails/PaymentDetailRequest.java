package com.example.ecommerce.Model.PaymentDetails;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PaymentDetailRequest {

    private LocalDate receivedDate;
    private Long scrapItemId;
    private BigDecimal amount;

    public LocalDate getReceivedDate() {
        return receivedDate;
    }

    public void setReceivedDate(LocalDate receivedDate) {
        this.receivedDate = receivedDate;
    }

    public Long getScrapItemId() {
        return scrapItemId;
    }

    public void setScrapItemId(Long scrapItemId) {
        this.scrapItemId = scrapItemId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    private Long userId;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}