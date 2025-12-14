package ws;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.Date;
import java.util.List;
@WebService(serviceName = "BankWS")
public class BankAccountService {

    @WebMethod(operationName = "ConversionEuroToDh")
    public double convertToDh(@WebParam(name = "montant") double amount){
        return amount * 11;
    }

    @WebMethod
    public Account getAccountNumber(@WebParam(name = "NumeroCompte") int accountNumber){
        return new Account(accountNumber,8000,new Date());
    }

    @WebMethod
    public List<Account> getAccounts(){
        return List.of(
                new Account(1,2000,new Date()),
                new Account(2,3000,new Date()),
                new Account(3,4000,new Date())
        );
    }
}
