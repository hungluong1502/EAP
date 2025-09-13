package BankingSystem.BankingMVCWebApp.Controllers;

import BankingSystem.BankingMVCWebApp.Models.AccountViewModel;
import BankingSystem.BankingMVCWebApp.Models.TransferViewModel;
import BankingSystem.BankingMVCWebApp.ServiceReference.BankingServiceClient;
import BankingSystem.BankingWCFService.Models.TransferResult;

import java.math.BigDecimal;

/**
 * Transfer Controller for money transfer operations
 * Simple Java class for demonstration purposes
 */
public class TransferController {
    
    private final BankingServiceClient bankingServiceClient;
    
    public TransferController() {
        this.bankingServiceClient = new BankingServiceClient();
    }
    
    /**
     * Process money transfer request
     * @param currentAccount Current logged in account
     * @param receiverCode Receiver account code
     * @param amount Transfer amount
     * @return TransferViewModel with result
     */
    public TransferViewModel processTransfer(AccountViewModel currentAccount, String receiverCode, BigDecimal amount) {
        TransferViewModel transferModel = new TransferViewModel();
        
        try {
            // Set transfer details
            transferModel.setFromAccountCode(currentAccount.getAccountCode());
            transferModel.setToAccountCode(receiverCode);
            transferModel.setAmount(amount);
            transferModel.setCustomerName(currentAccount.getCustomerName());
            transferModel.setCurrentBalance(currentAccount.getBalance());
            
            // Validate input
            String validationError = validateTransfer(receiverCode, amount);
            if (validationError != null) {
                transferModel.setSuccess(false);
                transferModel.setMessage(validationError);
                return transferModel;
            }
            
            // Call banking service
            TransferResult result = bankingServiceClient.transferMoney(
                currentAccount.getAccountCode(),
                receiverCode.trim(),
                amount
            );
            
            if (result != null) {
                transferModel.setSuccess(result.isSuccess());
                transferModel.setMessage(result.getMessage());
                transferModel.setTransactionId(result.getTransactionId());
                
                if (result.isSuccess()) {
                    // Update current balance after successful transfer
                    BigDecimal newBalance = currentAccount.getBalance().subtract(amount);
                    currentAccount.setBalance(newBalance);
                    transferModel.setCurrentBalance(newBalance);
                    
                    System.out.println("Transfer completed successfully. Transaction ID: " + result.getTransactionId());
                } else {
                    System.err.println("Transfer failed: " + result.getMessage());
                }
            } else {
                transferModel.setSuccess(false);
                transferModel.setMessage("Service call failed");
            }
            
        } catch (Exception e) {
            transferModel.setSuccess(false);
            transferModel.setMessage("System error occurred during transfer: " + e.getMessage());
            System.err.println("Transfer error: " + e.getMessage());
        }
        
        return transferModel;
    }
    
    /**
     * Validate transfer input
     * @param receiverCode Receiver account code
     * @param amount Transfer amount
     * @return validation error message or null if valid
     */
    public String validateTransfer(String receiverCode, BigDecimal amount) {
        if (receiverCode == null || receiverCode.trim().isEmpty()) {
            return "Receiver Code is required";
        }
        
        if (amount == null) {
            return "Amount is required";
        }
        
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return "Amount must be greater than zero";
        }
        
        // Additional validation: reasonable transfer limits
        if (amount.compareTo(new BigDecimal("10000000")) > 0) {
            return "Transfer amount exceeds maximum limit";
        }
        
        return null; // No validation errors
    }
    
    /**
     * Create initial transfer view model for display
     * @param currentAccount Current logged in account
     * @return TransferViewModel for display
     */
    public TransferViewModel createTransferViewModel(AccountViewModel currentAccount) {
        TransferViewModel transferModel = new TransferViewModel();
        transferModel.setFromAccountCode(currentAccount.getAccountCode());
        transferModel.setCustomerName(currentAccount.getCustomerName());
        transferModel.setCurrentBalance(currentAccount.getBalance());
        return transferModel;
    }
}