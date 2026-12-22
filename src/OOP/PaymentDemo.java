package OOP;

class Payment {
    void pay(int amt) { System.out.println("Paid " + amt); }
}

class Upi extends Payment {
    @Override void pay(int amt) { System.out.println("UPI payment amount : " + amt); }
}

class Card extends Payment {
    @Override void pay(int amt) { System.out.println("Card payment amount: " + amt); }
}

public class PaymentDemo {
    public static void main(String[] args) {
        Payment[] modes = { new Upi(), new Card() };
        for (Payment p : modes) p.pay(500);
    }
}