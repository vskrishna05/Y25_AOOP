// Case Study 4: E-Commerce Order Processing - Contract Testing
import java.util.*;

public class PaymentContractDemo {
    record PaymentResult(boolean success, String transactionId, String message) {}
    interface PaymentProcessor {
        /**
         * Preconditions: amount must be greater than zero; orderId is nonblank.
         * Postconditions: successful result has a transaction id; failed result has no id.
         * Invariant: processor never reports success for an invalid amount.
         */
        PaymentResult pay(String orderId, double amount);
    }

    static abstract class AbstractPaymentProcessor implements PaymentProcessor {
        public PaymentResult pay(String orderId, double amount) {
            if (orderId == null || orderId.isBlank() || amount <= 0)
                throw new IllegalArgumentException("Valid order id and positive amount required");
            return new PaymentResult(true, getClass().getSimpleName() + "-TXN-001", "Payment accepted");
        }
    }
    static class CreditCardProcessor extends AbstractPaymentProcessor {}
    static class UpiProcessor extends AbstractPaymentProcessor {}
    static class NetBankingProcessor extends AbstractPaymentProcessor {}

    static class DefectiveProcessor implements PaymentProcessor {
        public PaymentResult pay(String orderId, double amount) {
            // Intentional defect: accepts zero/negative amount and returns success without a transaction id.
            return new PaymentResult(true, null, "Paid");
        }
    }

    static void contractTests(String name, PaymentProcessor processor) {
        System.out.println("-- " + name + " --");
        PaymentResult valid = processor.pay("ORD-100", 250.0);
        boolean validPass = valid.success() && valid.transactionId() != null && !valid.transactionId().isBlank();
        System.out.println("Valid payment result: " + valid.success() + ", txn=" + valid.transactionId());
        System.out.println("Successful-payment postcondition: " + (validPass ? "PASS" : "FAIL"));
        boolean invalidRejected;
        try { processor.pay("ORD-101", -10.0); invalidRejected = false; }
        catch (IllegalArgumentException ex) { invalidRejected = true; }
        System.out.println("Invalid amount rejected: " + (invalidRejected ? "PASS" : "FAIL"));
    }

    public static void main(String[] args) {
        contractTests("Credit Card", new CreditCardProcessor());
        contractTests("UPI", new UpiProcessor());
        contractTests("Net Banking", new NetBankingProcessor());
        contractTests("Defective implementation (expected failures)", new DefectiveProcessor());
    }
}
