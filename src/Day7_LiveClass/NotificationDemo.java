package Day7_LiveClass;

interface DeliveryChannel {
    boolean send(String message);
}
class EmailChannel implements DeliveryChannel {
    private final String address;
    EmailChannel(String address) {
        this.address = address;
    }
    @Override
    public boolean send(String message) {
        if (message == null || message.isBlank()) {
            System.out.println("Email failed: empty message for " + address);
            return false;
        }
        System.out.println("Email sent to " + address + ": " + message);
        return true;
    }
}
class SmsChannel implements DeliveryChannel {
    private final String phoneNumber;
    SmsChannel(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    @Override
    public boolean send(String message) {
        if (message == null || message.isBlank()) {
            System.out.println("SMS failed: empty message for " + phoneNumber);
            return false;
        }
        System.out.println("SMS sent to " + phoneNumber + ": " + message);
        return true;
    }
}
class PushChannel implements DeliveryChannel {
    private final String deviceId;
    PushChannel(String deviceId) {
        this.deviceId = deviceId;
    }
    @Override
    public boolean send(String message) {
        if (message == null || message.isBlank()) {
            System.out.println("Push failed: empty message for " + deviceId);
            return false;
        }
        System.out.println("Push sent to " + deviceId + ": " + message);
        return true;
    }
}
class AlertService {
    void notifyUser(String message, DeliveryChannel channel) {
        if (channel != null && channel.send(message)) {
            System.out.println("Alert delivered!");
        } else {
            System.out.println("Alert not delivered: message failed.");
        }
    }
}
public class NotificationDemo {
    public static void main(String[] args) {
        AlertService alertService = new AlertService();

        alertService.notifyUser("Build passed", new EmailChannel("yasin@gmail.com"));
        alertService.notifyUser("OTP: 4829", new SmsChannel("+919876543210"));
        alertService.notifyUser("", new PushChannel("s23-device")); // triggers the else branch
    }
}