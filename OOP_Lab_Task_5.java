// Task 1: Parent class
class Payment {
    protected String customerName;
    protected double amount;

    public Payment(String customerName, double amount) {
        this.customerName = customerName;
        this.amount = amount;
    }

    // Common method that children will override
    public void pay() {
        System.out.println("Processing a generic payment of " + amount);
    }
}

// Task 2 + 3: Child classes, each overriding pay()
class CashPayment extends Payment {

    public CashPayment(String customerName, double amount) {
        super(customerName, amount);
    }

    @Override
    public void pay() {
        System.out.println(customerName + " paid " + amount + " in CASH at the counter.");
    }
}

class CardPayment extends Payment {
    private String cardNumber;

    public CardPayment(String customerName, double amount, String cardNumber) {
        super(customerName, amount);
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay() {
        String last4 = cardNumber.substring(cardNumber.length() - 4);
        System.out.println(customerName + " paid " + amount
                + " by CARD ending in " + last4 + ".");
    }
}

class OnlinePayment extends Payment {
    private String email;

    public OnlinePayment(String customerName, double amount, String email) {
        super(customerName, amount);
        this.email = email;
    }

    @Override
    public void pay() {
        System.out.println(customerName + " paid " + amount
                + " ONLINE. Receipt sent to " + email + ".");
    }
}

public class OOP_Lab_Task_5 {
    public static void main(String[] args) {

        // Task 4: Parent-class reference pointing to child objects
        Payment p1 = new CashPayment("Ali", 1500);
        Payment p2 = new CardPayment("Sara", 4200, "1234567812345678");
        Payment p3 = new OnlinePayment("Ahmed", 8000, "ahmed@example.com");

        // Task 5: Runtime polymorphism
        // The same call pay() runs a different version depending on the object type
        System.out.println("--- Using separate references ---");
        p1.pay();
        p2.pay();
        p3.pay();

        // Parent-class array holding all payment types
        System.out.println("\n--- Using a parent-class array ---");
        Payment[] payments = { p1, p2, p3 };
        for (Payment p : payments) {
            p.pay();
        }

        // Same reference variable, different objects at runtime
        System.out.println("\n--- One reference, changing objects ---");
        Payment p = new CashPayment("Zain", 500);
        p.pay();
        p = new CardPayment("Zain", 500, "8765432187654321");
        p.pay();
        p = new OnlinePayment("Zain", 500, "zain@example.com");
        p.pay();
    }
}