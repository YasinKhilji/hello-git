package OOP;

class Notification {
    protected String recipient;

    Notification(String recipient) {
        this.recipient = recipient;
    }

    void send(String message) {
        System.out.println("Sending notification to: " + recipient);
    }
}

class EmailNotification extends Notification {
    EmailNotification(String recipient) {
        super(recipient);
    }

    @Override
    void send(String message) {
        System.out.println("Sending Email notification to: " + recipient + " | Message: " + message);
    }
}

class WhatsappNotification extends Notification {
    WhatsappNotification(String recipient) {
        super(recipient);
    }

    @Override
    void send(String message) {
        System.out.println("Sending Whatsapp notification to: " + recipient + " | Message: " + message);
    }
}

class SMSNotification extends Notification {
    SMSNotification(String recipient) {
        super(recipient);
    }

    @Override
    void send(String message) {
        System.out.println("Sending SMS notification to: " + recipient + " | Message: " + message);
    }
}

public class NotificationDemo {
    public static void main(String[] args) {
        Notification[] channels = {
                new EmailNotification("krishna@gmail.com"),
                new WhatsappNotification("Hi...."),
                new SMSNotification("91 9013344467")
        };

        for (Notification n : channels) {
            n.send("Your order is out for delivery");
        }
    }
}