package BankingSystem.BankingMVCWebApp.Models;

import java.math.BigDecimal;

/**
 * Account model for MVC application
 */
public class AccountViewModel {
    private String accountCode;
    private String customerName;
    private BigDecimal balance;
    private boolean isActive;
    
    // Default constructor
    public AccountViewModel() {}
    
    // Constructor with parameters
    public AccountViewModel(String accountCode, String customerName, BigDecimal balance) {
        this.accountCode = accountCode;
        this.customerName = customerName;
        this.balance = balance;
        this.isActive = true;
    }
    
    // Getters and Setters
    public String getAccountCode() {
        return accountCode;
    }
    
    public void setAccountCode(String accountCode) {
        this.accountCode = accountCode;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    public BigDecimal getBalance() {
        return balance;
    }
    
    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean active) {
        isActive = active;
    }
}