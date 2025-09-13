package BankingSystem.BankingWCFService.Exceptions;

/**
 * Custom exception for banking service operations
 */
public class BankingServiceException extends Exception {
    
    private static final long serialVersionUID = 1L;
    private String errorCode;
    
    public BankingServiceException(String message) {
        super(message);
    }
    
    public BankingServiceException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }
    
    public BankingServiceException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public BankingServiceException(String message, String errorCode, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }
    
    public String getErrorCode() {
        return errorCode;
    }
    
    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }
}