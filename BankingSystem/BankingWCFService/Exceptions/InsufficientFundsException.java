package BankingSystem.BankingWCFService.Exceptions;

/**
 * Exception for insufficient funds during transfer
 */
public class InsufficientFundsException extends BankingServiceException {
    
    private static final long serialVersionUID = 1L;
    
    public InsufficientFundsException(String message) {
        super(message, "INSUFFICIENT_FUNDS");
    }
    
    public InsufficientFundsException(String message, Throwable cause) {
        super(message, "INSUFFICIENT_FUNDS", cause);
    }
}