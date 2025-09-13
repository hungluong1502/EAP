package BankingSystem.BankingMVCWebApp.Models;

import java.math.BigDecimal;

/**
 * Transfer model for MVC application
 */
public class TransferViewModel {
    private String fromAccountCode;
    private String toAccountCode;
    private BigDecimal amount;
    private String customerName;
    private BigDecimal currentBalance;
    private String message;
    private boolean isSuccess;
    private String transactionId;
    
    // Default constructor
    public TransferViewModel() {}
    
    // Getters and Setters
    public String getFromAccountCode() {
        return fromAccountCode;
    }
    
    public void setFromAccountCode(String fromAccountCode) {
        this.fromAccountCode = fromAccountCode;
    }
    
    public String getToAccountCode() {
        return toAccountCode;
    }
    
    public void setToAccountCode(String toAccountCode) {
        this.toAccountCode = toAccountCode;
    }
    
    public BigDecimal getAmount() {
        return amount;
    }
    
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    public BigDecimal getCurrentBalance() {
        return currentBalance;
    }
    
    public void setCurrentBalance(BigDecimal currentBalance) {
        this.currentBalance = currentBalance;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public boolean isSuccess() {
        return isSuccess;
    }
    
    public void setSuccess(boolean success) {
        isSuccess = success;
    }
    
    public String getTransactionId() {
        return transactionId;
    }
    
    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
}