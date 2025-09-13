package BankingSystem.BankingWCFService.Services;

import BankingSystem.BankingWCFService.Models.Account;
import BankingSystem.BankingWCFService.Models.TransferResult;
import BankingSystem.BankingWCFService.DataAccess.AccountRepository;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.logging.Logger;
import java.util.logging.Level;

import javax.jws.WebService;

/**
 * Banking Service Implementation
 * Implements the banking operations
 */
@WebService(endpointInterface = "BankingSystem.BankingWCFService.Services.IBankingService")
public class BankingService implements IBankingService {
    
    private static final Logger logger = Logger.getLogger(BankingService.class.getName());
    private final AccountRepository accountRepository;
    
    public BankingService() {
        this.accountRepository = new AccountRepository();
    }
    
    /**
     * Get account information based on account code and password
     * @param code Account code (pin code)
     * @param password Account password
     * @return Account information if authentication successful, null otherwise
     */
    @Override
    public Account getAccount(String code, String password) {
        try {
            logger.info("Login attempt for account: " + code);
            
            // Validate input parameters
            if (code == null || code.trim().isEmpty()) {
                logger.warning("Login failed: Account code is null or empty");
                return null;
            }
            
            if (password == null || password.trim().isEmpty()) {
                logger.warning("Login failed: Password is null or empty");
                return null;
            }
            
            // Get account from repository
            Account account = accountRepository.getAccount(code.trim(), password.trim());
            
            if (account != null) {
                logger.info("Login successful for account: " + code);
                return account;
            } else {
                logger.warning("Login failed: Invalid credentials for account: " + code);
                return null;
            }
            
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error during login for account: " + code, e);
            return null;
        }
    }
    
    /**
     * Transfer money between accounts
     * @param fromCode Source account code
     * @param toCode Destination account code  
     * @param amount Amount to transfer
     * @return TransferResult containing success status and message
     */
    @Override
    public TransferResult transferMoney(String fromCode, String toCode, BigDecimal amount) {
        String transactionId = UUID.randomUUID().toString();
        
        try {
            logger.info("Money transfer initiated - Transaction ID: " + transactionId + 
                       ", From: " + fromCode + ", To: " + toCode + ", Amount: " + amount);
            
            // Validate input parameters
            if (fromCode == null || fromCode.trim().isEmpty()) {
                return new TransferResult(false, "Source account code is required", transactionId);
            }
            
            if (toCode == null || toCode.trim().isEmpty()) {
                return new TransferResult(false, "Destination account code is required", transactionId);
            }
            
            if (amount == null) {
                return new TransferResult(false, "Transfer amount is required", transactionId);
            }
            
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                return new TransferResult(false, "Transfer amount must be greater than zero", transactionId);
            }
            
            // Check if source and destination are the same
            if (fromCode.trim().equals(toCode.trim())) {
                return new TransferResult(false, "Source and destination accounts cannot be the same", transactionId);
            }
            
            // Check if source account exists
            if (!accountRepository.accountExists(fromCode.trim())) {
                return new TransferResult(false, "Source account not found", transactionId);
            }
            
            // Check if destination account exists
            if (!accountRepository.accountExists(toCode.trim())) {
                return new TransferResult(false, "Destination account not found", transactionId);
            }
            
            // Get source account to check balance
            Account sourceAccount = accountRepository.getAccountByCode(fromCode.trim());
            if (sourceAccount.getBalance().compareTo(amount) < 0) {
                return new TransferResult(false, "Insufficient balance in source account", transactionId);
            }
            
            // Perform the transfer
            boolean transferSuccess = accountRepository.transferMoney(fromCode.trim(), toCode.trim(), amount);
            
            if (transferSuccess) {
                logger.info("Money transfer completed successfully - Transaction ID: " + transactionId);
                return new TransferResult(true, "Transfer completed successfully", transactionId);
            } else {
                logger.warning("Money transfer failed - Transaction ID: " + transactionId);
                return new TransferResult(false, "Transfer failed due to system error", transactionId);
            }
            
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error during money transfer - Transaction ID: " + transactionId, e);
            return new TransferResult(false, "Transfer failed due to system error: " + e.getMessage(), transactionId);
        }
    }
}