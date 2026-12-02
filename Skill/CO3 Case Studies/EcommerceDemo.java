interface Payment {
    void pay(double amount);
}

class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using card");
    }
}

class UpiPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using UPI");
    }
}

interface Product {
    String name();
}

class Book implements Product {
    public String name() { return "Java Book"; }
}

class ProductFactory {
    static Product create(String type) {
        if (type.equalsIgnoreCase("book")) return new Book();
        throw new IllegalArgumentException("Unknown product type");
    }
}

class Order {
    private final String customer;
    private final Product product;
    private final int quantity;

    private Order(Builder b) {
        customer = b.customer;
        product = b.product;
        quantity = b.quantity;
    }

    static class Builder {
        private String customer;
        private Product product;
        private int quantity;

        Builder customer(String value) { customer = value; return this; }
        Builder product(Product value) { product = value; return this; }
        Builder quantity(int value) { quantity = value; return this; }
        Order build() { return new Order(this); }
    }

    void display() {
        System.out.println("Order: " + product.name() + ", quantity: " + quantity
                + ", customer: " + customer);
    }
}

public class EcommerceDemo {
    public static void main(String[] args) {
        Product product = ProductFactory.create("book");
        Order order = new Order.Builder()
                .customer("Arun").product(product).quantity(2).build();
        order.display();

        Payment payment = new UpiPayment();
        payment.pay(1200.0);
    }
}
