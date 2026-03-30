package com.movieticket.model;

import com.movieticket.enums.PaymentStatus;
import java.util.Date;

public class Payment {
    private String id;
    private double amount;
    private Date paymentDate;
    private PaymentStatus status;
    private String transactionId;
    
    public Payment(String id, double amount, Date paymentDate, PaymentStatus status, String transactionId) {
        this.id = id;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.status = status;
        this.transactionId = transactionId;
    }
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    
    public Date getPaymentDate() { return paymentDate; }
    public void setPaymentDate(Date paymentDate) { this.paymentDate = paymentDate; }
    
    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }
    
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
}
