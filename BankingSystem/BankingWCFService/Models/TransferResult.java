package BankingSystem.BankingWCFService.Models;

import java.io.Serializable;

/**
 * Transfer result model for money transfer operations
 */
public class TransferResult implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private boolean success;
    private String message;
    private String transactionId;
    
    // Default constructor
    public TransferResult() {}
    
    // Constructor with parameters
    public TransferResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
    
    public TransferResult(boolean success, String message, String transactionId) {
        this.success = success;
        this.message = message;
        this.transactionId = transactionId;
    }
    
    // Getters and Setters
    public boolean isSuccess() {
        return success;
    }
    
    public void setSuccess(boolean success) {
        this.success = success;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public String getTransactionId() {
        return transactionId;
    }
    
    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
    
    @Override
    public String toString() {
        return "TransferResult{" +
                "success=" + success +
                ", message='" + message + '\'' +
                ", transactionId='" + transactionId + '\'' +
                '}';
    }
}