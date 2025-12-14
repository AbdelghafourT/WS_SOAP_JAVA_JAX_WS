import jakarta.xml.ws.Endpoint;
import ws.BankAccountService;

public class ServerJWS {
    public static void main(String[] args) {
        String url = "http://localhost:8080/";
        Endpoint.publish(url, new BankAccountService());
        System.out.println("Web service is now running... on :" + url);
    }
}
