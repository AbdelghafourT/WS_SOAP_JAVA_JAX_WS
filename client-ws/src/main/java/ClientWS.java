import proxy.Account;
import proxy.BankAccountService;
import proxy.BankWS;

public class ClientWS {
    public static void main(String[] args) {
        BankAccountService proxyWS = new BankWS().getBankAccountServicePort();
        double conversionEuroToDh = proxyWS.conversionEuroToDh(200);
        System.out.println("Euro To Dh: " + conversionEuroToDh);
        Account account = proxyWS.getAccountNumber(2);
        System.out.println("Account Number: " + account.getAccountNumber() + " Balance: " + account.getBalance() + " Date: " + account.getCreatedAt());

    }
}
