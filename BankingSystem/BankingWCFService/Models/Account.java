package BankingSystem.BankingWCFService.Models;

import java.math.BigDecimal;
import java.io.Serializable;

/**
 * Account model representing a bank account
 */
public class Account implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String accountCode;
    private String customerName;
    private String password;
    private BigDecimal balance;
    private boolean isActive;
    
    // Default constructor
    public Account() {}
    
    // Constructor with parameters
    public Account(String accountCode, String customerName, String password, BigDecimal balance) {
        this.accountCode = accountCode;
        this.customerName = customerName;
        this.password = password;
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
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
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
    
    @Override
    public String toString() {
        return "Account{" +
                "accountCode='" + accountCode + '\'' +
                ", customerName='" + customerName + '\'' +
                ", balance=" + balance +
                ", isActive=" + isActive +
                '}';
    }
}