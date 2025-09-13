package BankingSystem.BankingMVCWebApp.Models;

/**
 * Login model for MVC application
 */
public class LoginViewModel {
    private String customerCode;
    private String securityCode;
    private String errorMessage;
    
    // Default constructor
    public LoginViewModel() {}
    
    // Constructor with parameters
    public LoginViewModel(String customerCode, String securityCode) {
        this.customerCode = customerCode;
        this.securityCode = securityCode;
    }
    
    // Getters and Setters
    public String getCustomerCode() {
        return customerCode;
    }
    
    public void setCustomerCode(String customerCode) {
        this.customerCode = customerCode;
    }
    
    public String getSecurityCode() {
        return securityCode;
    }
    
    public void setSecurityCode(String securityCode) {
        this.securityCode = securityCode;
    }
    
    public String getErrorMessage() {
        return errorMessage;
    }
    
    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}