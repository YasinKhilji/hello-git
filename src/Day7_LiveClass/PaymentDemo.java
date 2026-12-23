package Day7_LiveClass;

interface PaymentMethod {
    boolean pay(double amount);
}

class UPIPayment implements PaymentMethod {
    private final String upiId;

    UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0) {
            System.out.println("UPI payment failed: invalid amount for " + upiId);
            return false;
        }
        System.out.println("Paid Rs " + amount + " via UPI (" + upiId + ")");
        return true;
    }
}

class CardPayment implements PaymentMethod {
    private final String lastFourDigits;

    CardPayment(String lastFourDigits) {
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0) {
            System.out.println("Card payment failed: invalid amount for card ending " + lastFourDigits);
            return false;
        }
        System.out.println("Paid Rs " + amount + " via Card ending with " + lastFourDigits);
        return true;
    }
}

class CashOnDelivery implements PaymentMethod {
    @Override
    public boolean pay(double amount) {
        if (amount <= 0) {
            System.out.println("Cash not received.");
            return false;
        }
        System.out.println("Paid Rs " + amount + " via Cash");
        return true;
    }
}

class Checkout {
    void placeOrder(double total, PaymentMethod method) {
        if (method != null && method.pay(total)) {
            System.out.println("Order confirmed!");
        } else {
            System.out.println("Order not confirmed: payment was not received.");
        }
    }
}

public class PaymentDemo {
    public static void main(String[] args) {
        Checkout chkt = new Checkout();

        chkt.placeOrder(1250.0, new UPIPayment("yasin@okaxis"));
        chkt.placeOrder(3499.0, new CardPayment("9081"));
        chkt.placeOrder(0.0, new CashOnDelivery()); // triggers the else branch
    }
}