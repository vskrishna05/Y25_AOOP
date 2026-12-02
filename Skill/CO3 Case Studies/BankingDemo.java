import java.util.ArrayList;
import java.util.List;

interface PaymentGateway {
    void transfer(double amount);
}

class ExternalGateway {
    void makePayment(double value) {
        System.out.println("External gateway processed Rs." + value);
    }
}

class GatewayAdapter implements PaymentGateway {
    private final ExternalGateway gateway;
    GatewayAdapter(ExternalGateway gateway) { this.gateway = gateway; }
    public void transfer(double amount) { gateway.makePayment(amount); }
}

class TransactionProxy implements PaymentGateway {
    private final PaymentGateway target;
    TransactionProxy(PaymentGateway target) { this.target = target; }
    public void transfer(double amount) {
        if (amount <= 0) {
            System.out.println("Transaction rejected: invalid amount");
            return;
        }
        System.out.println("Security check passed");
        target.transfer(amount);
    }
}

class LoggingDecorator implements PaymentGateway {
    private final PaymentGateway target;
    LoggingDecorator(PaymentGateway target) { this.target = target; }
    public void transfer(double amount) {
        System.out.println("Audit: transfer requested");
        target.transfer(amount);
        System.out.println("Audit: transfer completed");
    }
}

interface TransactionListener {
    void onTransaction(String message);
}

class CustomerNotifier implements TransactionListener {
    public void onTransaction(String message) {
        System.out.println("Customer notification: " + message);
    }
}

class TransactionService {
    private final List<TransactionListener> listeners = new ArrayList<>();
    void addListener(TransactionListener listener) { listeners.add(listener); }
    void complete(String message) {
        for (TransactionListener listener : listeners)
            listener.onTransaction(message);
    }
}

public class BankingDemo {
    public static void main(String[] args) {
        PaymentGateway gateway = new GatewayAdapter(new ExternalGateway());
        gateway = new LoggingDecorator(new TransactionProxy(gateway));
        gateway.transfer(1500);

        TransactionService service = new TransactionService();
        service.addListener(new CustomerNotifier());
        service.complete("Your transfer of Rs.1500 was successful.");
    }
}
