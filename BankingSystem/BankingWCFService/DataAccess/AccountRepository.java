package BankingSystem.BankingWCFService.DataAccess;

import BankingSystem.BankingWCFService.Models.Account;
import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Data Access Layer for Account operations
 * In a real application, this would connect to a database
 */
public class AccountRepository {
    
    // In-memory storage for demo purposes (replace with actual database in production)
    private static final Map<String, Account> accounts = new ConcurrentHashMap<>();
    
    // Initialize with sample data
    static {
        accounts.put("123456789", new Account("123456789", "Ahn Ferguson", "password", new BigDecimal("500000.00")));
        accounts.put("987654321", new Account("987654321", "John Smith", "password123", new BigDecimal("250000.00")));
        accounts.put("111111111", new Account("111111111", "Alice Johnson", "mypass", new BigDecimal("1000000.00")));
        accounts.put("222222222", new Account("222222222", "Bob Brown", "securepass", new BigDecimal("750000.00")));
        accounts.put("333333333", new Account("333333333", "Carol White", "password456", new BigDecimal("300000.00")));
    }
    
    /**
     * Get account by code and password
     * @param accountCode The account code
     * @param password The account password
     * @return Account if found and password matches, null otherwise
     */
    public Account getAccount(String accountCode, String password) {
        Account account = accounts.get(accountCode);
        if (account != null && account.getPassword().equals(password) && account.isActive()) {
            // Return a copy without the password for security
            Account safeAccount = new Account();
            safeAccount.setAccountCode(account.getAccountCode());
            safeAccount.setCustomerName(account.getCustomerName());
            safeAccount.setBalance(account.getBalance());
            safeAccount.setActive(account.isActive());
            return safeAccount;
        }
        return null;
    }
    
    /**
     * Get account by code only (for transfer operations)
     * @param accountCode The account code
     * @return Account if found, null otherwise
     */
    public Account getAccountByCode(String accountCode) {
        Account account = accounts.get(accountCode);
        if (account != null && account.isActive()) {
            return account;
        }
        return null;
    }
    
    /**
     * Update account balance
     * @param accountCode The account code
     * @param newBalance The new balance
     * @return true if update successful, false otherwise
     */
    public boolean updateBalance(String accountCode, BigDecimal newBalance) {
        Account account = accounts.get(accountCode);
        if (account != null && account.isActive()) {
            account.setBalance(newBalance);
            return true;
        }
        return false;
    }
    
    /**
     * Transfer money between accounts
     * @param fromAccountCode Source account code
     * @param toAccountCode Destination account code
     * @param amount Amount to transfer
     * @return true if transfer successful, false otherwise
     */
    public synchronized boolean transferMoney(String fromAccountCode, String toAccountCode, BigDecimal amount) {
        Account fromAccount = accounts.get(fromAccountCode);
        Account toAccount = accounts.get(toAccountCode);
        
        // Validate accounts exist and are active
        if (fromAccount == null || !fromAccount.isActive()) {
            return false;
        }
        
        if (toAccount == null || !toAccount.isActive()) {
            return false;
        }
        
        // Validate sufficient balance
        if (fromAccount.getBalance().compareTo(amount) < 0) {
            return false;
        }
        
        // Validate positive amount
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        
        // Perform transfer
        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
        toAccount.setBalance(toAccount.getBalance().add(amount));
        
        return true;
    }
    
    /**
     * Check if account exists
     * @param accountCode The account code
     * @return true if account exists and is active, false otherwise
     */
    public boolean accountExists(String accountCode) {
        Account account = accounts.get(accountCode);
        return account != null && account.isActive();
    }
}