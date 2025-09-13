package BankingSystem.BankingWCFService.Services;

import BankingSystem.BankingWCFService.Models.Account;
import BankingSystem.BankingWCFService.Models.TransferResult;
import java.math.BigDecimal;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

/**
 * Banking Service Interface
 * Defines the contract for banking operations
 */
@WebService
public interface IBankingService {
    
    /**
     * Get account information based on account code and password
     * @param code Account code
     * @param password Account password
     * @return Account information if authentication successful, null otherwise
     */
    @WebMethod
    Account getAccount(@WebParam(name = "code") String code, 
                      @WebParam(name = "password") String password);
    
    /**
     * Transfer money between accounts
     * @param fromCode Source account code
     * @param toCode Destination account code  
     * @param amount Amount to transfer
     * @return TransferResult containing success status and message
     */
    @WebMethod
    TransferResult transferMoney(@WebParam(name = "fromCode") String fromCode,
                               @WebParam(name = "toCode") String toCode,
                               @WebParam(name = "amount") BigDecimal amount);
}