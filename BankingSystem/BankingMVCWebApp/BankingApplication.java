package BankingSystem.BankingMVCWebApp;

import BankingSystem.BankingMVCWebApp.Controllers.AccountController;
import BankingSystem.BankingMVCWebApp.Controllers.TransferController;
import BankingSystem.BankingMVCWebApp.Models.AccountViewModel;
import BankingSystem.BankingMVCWebApp.Models.LoginViewModel;
import BankingSystem.BankingMVCWebApp.Models.TransferViewModel;

import java.math.BigDecimal;
import java.util.Scanner;

/**
 * Main application class to demonstrate the banking system
 * Console-based demo application
 */
public class BankingApplication {
    
    private static final Scanner scanner = new Scanner(System.in);
    private static AccountController accountController = new AccountController();
    private static TransferController transferController = new TransferController();
    private static AccountViewModel currentAccount = null;
    
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("    DEMO MONEY TRANSFER BANKING SYSTEM");
        System.out.println("==============================================");
        System.out.println();
        
        try {
            // Login process
            if (performLogin()) {
                // Transfer process
                performTransferLoop();
            }
        } catch (Exception e) {
            System.err.println("Application error: " + e.getMessage());
        } finally {
            scanner.close();
        }
        
        System.out.println("Thank you for using Demo Money Transfer System!");
    }
    
    private static boolean performLogin() {
        System.out.println("LOGIN PAGE");
        System.out.println("----------");
        
        int attempts = 0;
        final int maxAttempts = 3;
        
        while (attempts < maxAttempts) {
            try {
                System.out.print("Customer Code: ");
                String customerCode = scanner.nextLine().trim();
                
                System.out.print("Security Code: ");
                String securityCode = scanner.nextLine().trim();
                
                // Validate login
                String validationError = accountController.validateLogin(
                    new LoginViewModel(customerCode, securityCode)
                );
                
                if (validationError != null) {
                    System.out.println("Error: " + validationError);
                    attempts++;
                    continue;
                }
                
                // Process login
                currentAccount = accountController.processLogin(customerCode, securityCode);
                
                if (currentAccount != null) {
                    System.out.println();
                    System.out.println("✓ Login successful!");
                    System.out.println("Welcome, " + currentAccount.getCustomerName());
                    System.out.println("Account: " + currentAccount.getAccountCode());
                    System.out.println("Current Balance: $" + currentAccount.getBalance());
                    System.out.println();
                    return true;
                } else {
                    attempts++;
                    System.out.println("✗ Invalid Customer Code or Security Code");
                    System.out.println("Attempts remaining: " + (maxAttempts - attempts));
                }
                
            } catch (Exception e) {
                System.err.println("Login error: " + e.getMessage());
                attempts++;
            }
        }
        
        System.out.println("Maximum login attempts exceeded. Access denied.");
        return false;
    }
    
    private static void performTransferLoop() {
        System.out.println("TRANSFER PAGE");
        System.out.println("-------------");
        
        while (true) {
            try {
                displayTransferMenu();
                
                System.out.print("Choose option (1-3): ");
                String choice = scanner.nextLine().trim();
                
                switch (choice) {
                    case "1":
                        performTransfer();
                        break;
                    case "2":
                        displayAccountInfo();
                        break;
                    case "3":
                        System.out.println("Logging out...");
                        return;
                    default:
                        System.out.println("Invalid option. Please choose 1, 2, or 3.");
                }
                
                System.out.println();
                
            } catch (Exception e) {
                System.err.println("Transfer error: " + e.getMessage());
            }
        }
    }
    
    private static void displayTransferMenu() {
        System.out.println();
        System.out.println("--- TRANSFER MENU ---");
        System.out.println("1. Make Transfer");
        System.out.println("2. View Account Info");
        System.out.println("3. Logout");
        System.out.println();
    }
    
    private static void performTransfer() {
        System.out.println();
        System.out.println("--- MONEY TRANSFER ---");
        
        try {
            System.out.print("Receiver Code: ");
            String receiverCode = scanner.nextLine().trim();
            
            System.out.print("Amount: $");
            String amountStr = scanner.nextLine().trim();
            
            // Validate amount
            BigDecimal amount;
            try {
                amount = new BigDecimal(amountStr);
            } catch (NumberFormatException e) {
                System.out.println("✗ Invalid amount format");
                return;
            }
            
            // Process transfer
            TransferViewModel result = transferController.processTransfer(
                currentAccount, receiverCode, amount
            );
            
            System.out.println();
            if (result.isSuccess()) {
                System.out.println("✓ Transfer completed successfully!");
                System.out.println("Transaction ID: " + result.getTransactionId());
                System.out.println("Amount Transferred: $" + result.getAmount());
                System.out.println("New Balance: $" + result.getCurrentBalance());
                
                // Update current account balance
                currentAccount.setBalance(result.getCurrentBalance());
            } else {
                System.out.println("✗ Transfer failed: " + result.getMessage());
            }
            
        } catch (Exception e) {
            System.err.println("Transfer processing error: " + e.getMessage());
        }
    }
    
    private static void displayAccountInfo() {
        System.out.println();
        System.out.println("--- ACCOUNT INFORMATION ---");
        System.out.println("Customer Name: " + currentAccount.getCustomerName());
        System.out.println("Account Code: " + currentAccount.getAccountCode());
        System.out.println("Current Balance: $" + currentAccount.getBalance());
        System.out.println();
        
        // Display sample accounts for reference
        System.out.println("--- AVAILABLE ACCOUNTS FOR TRANSFER ---");
        System.out.println("123456789 - Ahn Ferguson");
        System.out.println("987654321 - John Smith");
        System.out.println("111111111 - Alice Johnson");
        System.out.println("222222222 - Bob Brown");
        System.out.println("333333333 - Carol White");
    }
}