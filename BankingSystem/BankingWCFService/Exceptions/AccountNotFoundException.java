package BankingSystem.BankingWCFService.Exceptions;

/**
 * Exception for account not found errors
 */
public class AccountNotFoundException extends BankingServiceException {
    
    private static final long serialVersionUID = 1L;
    
    public AccountNotFoundException(String message) {
        super(message, "ACCOUNT_NOT_FOUND");
    }
    
    public AccountNotFoundException(String message, Throwable cause) {
        super(message, "ACCOUNT_NOT_FOUND", cause);
    }
}