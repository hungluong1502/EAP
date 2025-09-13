package BankingSystem.BankingMVCWebApp.ServiceReference;

import BankingSystem.BankingWCFService.Models.Account;
import BankingSystem.BankingWCFService.Models.TransferResult;
import BankingSystem.BankingWCFService.Services.IBankingService;

import java.math.BigDecimal;
import java.net.URL;
import javax.xml.namespace.QName;
import javax.xml.ws.Service;

/**
 * Service client for consuming the Banking WCF Service
 */
public class BankingServiceClient {
    
    private IBankingService bankingService;
    private static final String SERVICE_URL = "http://localhost:8080/BankingService?wsdl";
    private static final String NAMESPACE_URI = "http://Services.BankingWCFService.BankingSystem/";
    private static final String SERVICE_NAME = "BankingServiceService";
    
    public BankingServiceClient() {
        initializeService();
    }
    
    private void initializeService() {
        try {
            URL wsdlUrl = new URL(SERVICE_URL);
            QName qname = new QName(NAMESPACE_URI, SERVICE_NAME);
            Service service = Service.create(wsdlUrl, qname);
            bankingService = service.getPort(IBankingService.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize banking service client", e);
        }
    }
    
    /**
     * Get account information
     * @param code Account code
     * @param password Account password
     * @return Account information or null if authentication fails
     */
    public Account getAccount(String code, String password) {
        try {
            return bankingService.getAccount(code, password);
        } catch (Exception e) {
            System.err.println("Error calling getAccount service: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Transfer money between accounts
     * @param fromCode Source account code
     * @param toCode Destination account code
     * @param amount Amount to transfer
     * @return Transfer result
     */
    public TransferResult transferMoney(String fromCode, String toCode, BigDecimal amount) {
        try {
            return bankingService.transferMoney(fromCode, toCode, amount);
        } catch (Exception e) {
            System.err.println("Error calling transferMoney service: " + e.getMessage());
            return new TransferResult(false, "Service call failed: " + e.getMessage());
        }
    }
}