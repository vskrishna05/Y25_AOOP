import java.util.*;
import java.util.function.*;
import java.util.stream.*;
import java.lang.annotation.*;
import java.lang.reflect.*;

public class CO3Combined {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        String[] topics = {
            "Blast Radius and Dependency Inversion", "SOLID Principles",
            "Factory Pattern", "Builder Pattern", "Singleton Pattern",
            "Adapter Pattern", "Decorator Pattern", "Proxy Pattern",
            "Strategy Pattern", "Observer Pattern", "Event Safety",
            "Command Pattern", "Lambdas and Streams", "God Class Refactoring",
            "Reflection and Annotations", "State Machine", "Compile-Time Checks"
        };
        while (true) {
            System.out.println("\\n===== CO3 JAVA PROGRAMS =====");
            for (int i = 0; i < topics.length; i++)
                System.out.println((i + 1) + ". " + topics[i]);
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice;
            try { choice = Integer.parseInt(input.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a number."); continue; }
            if (choice == 0) { System.out.println("Program closed."); break; }
            switch (choice) {
                case 1: blastRadius(); break;
                case 2: solid(); break;
                case 3: factory(); break;
                case 4: builder(); break;
                case 5: singleton(); break;
                case 6: adapter(); break;
                case 7: decorator(); break;
                case 8: proxy(); break;
                case 9: strategy(); break;
                case 10: observer(); break;
                case 11: eventSafety(); break;
                case 12: command(); break;
                case 13: streams(); break;
                case 14: godClass(); break;
                case 15: reflection(); break;
                case 16: stateMachine(); break;
                case 17: compileTime(); break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // 1. Dependency Inversion reduces the change blast radius.
    interface Payment { void pay(double amount); }
    static class Upi implements Payment {
        public void pay(double amount) { System.out.println("UPI payment: Rs." + amount); }
    }
    static class Card implements Payment {
        public void pay(double amount) { System.out.println("Card payment: Rs." + amount); }
    }
    static class Booking {
        Payment payment;
        Booking(Payment p) { payment = p; }
        void confirm() { System.out.println("Booking confirmed"); payment.pay(500); }
    }
    static void blastRadius() {
        System.out.println("\\n--- Blast Radius and DIP ---");
        new Booking(new Upi()).confirm();
        System.out.println("Change the payment implementation without changing Booking.");
    }

    // 2. SOLID principles and interface segregation.
    interface Work { void work(); }
    interface Eat { void eat(); }
    static class Employee implements Work, Eat {
        public void work() { System.out.println("Employee is working"); }
        public void eat() { System.out.println("Employee is eating"); }
    }
    static void solid() {
        System.out.println("\\n--- SOLID Principles ---");
        Employee e = new Employee(); e.work(); e.eat();
        System.out.println("SRP: one responsibility; OCP: extend without modifying.");
        System.out.println("LSP: safe substitution; ISP: focused interfaces; DIP: depend on abstractions.");
    }

    // 3. Factory Pattern.
    interface Transport { void deliver(); }
    static class Truck implements Transport {
        public void deliver() { System.out.println("Goods delivered by truck"); }
    }
    static class Ship implements Transport {
        public void deliver() { System.out.println("Goods delivered by ship"); }
    }
    static Transport makeTransport(String type) {
        if (type.equalsIgnoreCase("truck")) return new Truck();
        if (type.equalsIgnoreCase("ship")) return new Ship();
        throw new IllegalArgumentException("Unknown transport");
    }
    static void factory() {
        System.out.println("\\n--- Factory Pattern ---");
        makeTransport("truck").deliver();
    }

    // 4. Builder Pattern.
    static class Student {
        String name, department; int age;
        Student(Builder b) { name=b.name; age=b.age; department=b.department; }
        static class Builder {
            String name, department; int age;
            Builder name(String v) { name=v; return this; }
            Builder age(int v) { age=v; return this; }
            Builder department(String v) { department=v; return this; }
            Student build() { return new Student(this); }
        }
        public String toString() { return name + ", " + age + ", " + department; }
    }
    static void builder() {
        System.out.println("\\n--- Builder Pattern ---");
        Student s = new Student.Builder().name("Anu").age(20).department("CSE").build();
        System.out.println("Student: " + s);
    }

    // 5. Singleton Pattern.
    static class AppConfig {
        private static final AppConfig INSTANCE = new AppConfig();
        private AppConfig() {}
        static AppConfig getInstance() { return INSTANCE; }
        void show() { System.out.println("Shared configuration instance"); }
    }
    static void singleton() {
        System.out.println("\\n--- Singleton Pattern ---");
        AppConfig a=AppConfig.getInstance(), b=AppConfig.getInstance();
        a.show(); System.out.println("Same object: " + (a==b));
    }

    // 6. Adapter Pattern.
    interface Usb { void connect(); }
    static class LegacyPrinter { void oldConnection() { System.out.println("Legacy printer connected"); } }
    static class PrinterAdapter implements Usb {
        LegacyPrinter printer;
        PrinterAdapter(LegacyPrinter p) { printer=p; }
        public void connect() { printer.oldConnection(); }
    }
    static void adapter() {
        System.out.println("\\n--- Adapter Pattern ---");
        Usb device=new PrinterAdapter(new LegacyPrinter()); device.connect();
    }

    // 7. Decorator Pattern.
    interface Coffee { String description(); int cost(); }
    static class BasicCoffee implements Coffee {
        public String description() { return "Coffee"; }
        public int cost() { return 50; }
    }
    static class Milk implements Coffee {
        Coffee coffee;
        Milk(Coffee c) { coffee=c; }
        public String description() { return coffee.description()+" + milk"; }
        public int cost() { return coffee.cost()+10; }
    }
    static void decorator() {
        System.out.println("\\n--- Decorator Pattern ---");
        Coffee c=new Milk(new BasicCoffee());
        System.out.println(c.description()); System.out.println("Cost: Rs."+c.cost());
    }

    // 8. Proxy Pattern.
    interface Document { void display(); }
    static class RealDocument implements Document {
        public void display() { System.out.println("Displaying protected document"); }
    }
    static class DocumentProxy implements Document {
        boolean allowed; RealDocument real;
        DocumentProxy(boolean a) { allowed=a; }
        public void display() {
            if (!allowed) { System.out.println("Access denied"); return; }
            if (real==null) real=new RealDocument();
            real.display();
        }
    }
    static void proxy() {
        System.out.println("\\n--- Proxy Pattern ---");
        new DocumentProxy(true).display(); new DocumentProxy(false).display();
    }

    // 9. Strategy Pattern.
    interface Discount { double apply(double amount); }
    static class FestivalDiscount implements Discount {
        public double apply(double amount) { return amount*0.9; }
    }
    static class NoDiscount implements Discount {
        public double apply(double amount) { return amount; }
    }
    static void strategy() {
        System.out.println("\\n--- Strategy Pattern ---");
        Discount d=new FestivalDiscount();
        System.out.println("Festival price: Rs."+d.apply(1000));
        d=new NoDiscount(); System.out.println("Normal price: Rs."+d.apply(1000));
    }

    // 10. Observer Pattern.
    interface Observer { void update(String msg); }
    static class Subscriber implements Observer {
        String name; Subscriber(String n) { name=n; }
        public void update(String msg) { System.out.println(name+" received: "+msg); }
    }
    static class News {
        List<Observer> users=new ArrayList<>();
        void subscribe(Observer o) { users.add(o); }
        void publish(String msg) { for (Observer o:users) o.update(msg); }
    }
    static void observer() {
        System.out.println("\\n--- Observer Pattern ---");
        News n=new News(); n.subscribe(new Subscriber("User 1"));
        n.subscribe(new Subscriber("User 2")); n.publish("News update");
    }

    // 11. Event safety: snapshot iteration and listener exception isolation.
    interface Listener { void onEvent(String event); }
    static class Publisher {
        List<Listener> listeners=new ArrayList<>();
        void add(Listener l) { listeners.add(l); }
        void publish(String event) {
            for (Listener l:new ArrayList<>(listeners)) {
                try { l.onEvent(event); }
                catch (RuntimeException ex) { System.out.println("One listener failed; continuing."); }
            }
        }
    }
    static void eventSafety() {
        System.out.println("\\n--- Event Safety ---");
        Publisher p=new Publisher();
        p.add(e->System.out.println("Listener 1: "+e));
        p.add(e->{ throw new RuntimeException(); });
        p.add(e->System.out.println("Listener 3: "+e));
        p.publish("Emergency alert");
    }

    // 12. Command Pattern.
    interface Command { void execute(); }
    static class Light {
        void on() { System.out.println("Light switched ON"); }
    }
    static class LightOn implements Command {
        Light light; LightOn(Light l) { light=l; }
        public void execute() { light.on(); }
    }
    static void command() {
        System.out.println("\\n--- Command Pattern ---");
        Command c=new LightOn(new Light()); c.execute();
    }

    // 13. Lambdas and Streams.
    static void streams() {
        System.out.println("\\n--- Lambdas and Streams ---");
        List<Integer> nums=Arrays.asList(1,2,3,4,5,6);
        List<Integer> result=nums.stream().filter(n->n%2==0)
                .map(n->n*n).collect(Collectors.toList());
        System.out.println("Squares of even numbers: "+result);
        nums.forEach(n->System.out.print(n+" ")); System.out.println();
    }

    // 14. Split a God Class into focused services.
    static class OrderService { void place() { System.out.println("Order placed"); } }
    static class PaymentService { void pay() { System.out.println("Payment processed"); } }
    static class InvoiceService { void create() { System.out.println("Invoice generated"); } }
    static void godClass() {
        System.out.println("\\n--- God Class Refactoring ---");
        new OrderService().place(); new PaymentService().pay(); new InvoiceService().create();
        System.out.println("Each class now has a focused responsibility.");
    }

    // 15. Reflection and custom annotations.
    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.TYPE)
    @interface DomainService {}
    @DomainService
    static class BookingService { public void book() { System.out.println("Booking completed"); } }
    static void reflection() {
        System.out.println("\\n--- Reflection and Annotations ---");
        Class<?> c=BookingService.class;
        System.out.println("Class: "+c.getSimpleName());
        System.out.println("Has @DomainService: "+c.isAnnotationPresent(DomainService.class));
        try {
            Object obj=c.getDeclaredConstructor().newInstance();
            c.getMethod("book").invoke(obj);
        } catch (ReflectiveOperationException ex) { System.out.println("Reflection error"); }
    }

    // 16. State Machine.
    enum DoorState { CLOSED, OPEN }
    static class Door {
        DoorState state=DoorState.CLOSED;
        void open() {
            if (state==DoorState.CLOSED) { state=DoorState.OPEN; System.out.println("Door opened"); }
            else System.out.println("Door already open");
        }
        void close() {
            if (state==DoorState.OPEN) { state=DoorState.CLOSED; System.out.println("Door closed"); }
            else System.out.println("Door already closed");
        }
    }
    static void stateMachine() {
        System.out.println("\\n--- State Machine ---");
        Door d=new Door(); System.out.println("State: "+d.state);
        d.open(); System.out.println("State: "+d.state); d.close(); System.out.println("State: "+d.state);
    }

    // 17. Compile-time checks using interfaces, types and @Override.
    interface Printable { void print(); }
    static class Report implements Printable {
        @Override public void print() { System.out.println("Report printed"); }
    }
    static void compileTime() {
        System.out.println("\\n--- Compile-Time Checks ---");
        Printable p=new Report(); p.print();
        System.out.println("The compiler checks interface implementation and method signatures.");
    }
}
