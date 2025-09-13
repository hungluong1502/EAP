package BankingSystem.BankingMVCWebApp.Controllers;

import BankingSystem.BankingMVCWebApp.Models.AccountViewModel;
import BankingSystem.BankingMVCWebApp.Models.LoginViewModel;
import BankingSystem.BankingMVCWebApp.ServiceReference.BankingServiceClient;
import BankingSystem.BankingWCFService.Models.Account;

/**
 * Account Controller for login operations
 * Simple Java class for demonstration purposes
 */
public class AccountController {
    
    private final BankingServiceClient bankingServiceClient;
    
    public AccountController() {
        this.bankingServiceClient = new BankingServiceClient();
    }
    
    /**
     * Process login request
     * @param customerCode Customer account code
     * @param securityCode Security/password code
     * @return AccountViewModel if login successful, null otherwise
     */
    public AccountViewModel processLogin(String customerCode, String securityCode) {
        try {
            // Validate input
            if (customerCode == null || customerCode.trim().isEmpty()) {
                System.err.println("Customer Code is required");
                return null;
            }
            
            if (securityCode == null || securityCode.trim().isEmpty()) {
                System.err.println("Security Code is required");
                return null;
            }
            
            // Call banking service
            Account account = bankingServiceClient.getAccount(
                customerCode.trim(), 
                securityCode.trim()
            );
            
            if (account != null) {
                // Login successful - create view model
                AccountViewModel accountViewModel = new AccountViewModel(
                    account.getAccountCode(),
                    account.getCustomerName(),
                    account.getBalance()
                );
                
                System.out.println("Login successful for: " + account.getCustomerName());
                return accountViewModel;
            } else {
                // Login failed
                System.err.println("Invalid Customer Code or Security Code");
                return null;
            }
            
        } catch (Exception e) {
            System.err.println("System error occurred during login: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Validate login credentials
     * @param loginModel Login model with credentials
     * @return validation result message
     */
    public String validateLogin(LoginViewModel loginModel) {
        if (loginModel.getCustomerCode() == null || loginModel.getCustomerCode().trim().isEmpty()) {
            return "Customer Code is required";
        }
        
        if (loginModel.getSecurityCode() == null || loginModel.getSecurityCode().trim().isEmpty()) {
            return "Security Code is required";
        }
        
        return null; // No validation errors
    }
}