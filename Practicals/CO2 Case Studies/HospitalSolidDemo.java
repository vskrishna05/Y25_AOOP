// Case Study 5: Hospital Management - SOLID and Design Patterns
import java.util.*;

public class HospitalSolidDemo {
    interface PaymentStrategy { void pay(double amount); }
    static class CashPayment implements PaymentStrategy {
        public void pay(double amount) { System.out.println("Cash payment: Rs." + amount); }
    }
    static class UpiPayment implements PaymentStrategy {
        public void pay(double amount) { System.out.println("UPI payment: Rs." + amount); }
    }

    // Factory pattern creates the required payment strategy.
    static class PaymentFactory {
        static PaymentStrategy create(String type) {
            return switch (type.toLowerCase()) {
                case "cash" -> new CashPayment();
                case "upi" -> new UpiPayment();
                default -> throw new IllegalArgumentException("Unsupported payment type: " + type);
            };
        }
    }

    // SRP: registration stores patient details; billing handles invoices separately.
    record Patient(String id, String name) {}
    static class PatientRegistration {
        Patient register(String id, String name) { return new Patient(id, name); }
    }
    static class BillingService {
        private final PaymentStrategy payment;
        BillingService(PaymentStrategy payment) { this.payment = payment; }
        void generateBill(double amount) { payment.pay(amount); }
    }

    // Observer pattern: appointment events notify registered listeners.
    interface AppointmentListener { void onAppointmentBooked(String patientId); }
    static class NotificationService implements AppointmentListener {
        public void onAppointmentBooked(String id) { System.out.println("Notification sent for patient " + id); }
    }
    static class AppointmentService {
        private final List<AppointmentListener> listeners = new ArrayList<>();
        void addListener(AppointmentListener listener) { listeners.add(listener); }
        void book(String patientId) {
            System.out.println("Appointment booked for " + patientId);
            listeners.forEach(l -> l.onAppointmentBooked(patientId));
        }
    }

    public static void main(String[] args) {
        Patient patient = new PatientRegistration().register("P101", "Anita");
        System.out.println("Patient registered: " + patient.id() + " - " + patient.name());
        BillingService billing = new BillingService(PaymentFactory.create("upi"));
        billing.generateBill(1500);
        AppointmentService appointments = new AppointmentService();
        appointments.addListener(new NotificationService());
        appointments.book(patient.id());
        System.out.println("SOLID demo: SRP (separate services), DIP (strategy interface), OCP (add strategy),");
        System.out.println("Factory selects payment; Observer sends appointment notifications.");
    }
}
