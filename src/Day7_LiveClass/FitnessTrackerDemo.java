package Day7_LiveClass;

interface Clock {
    void showTime();
}
interface FitnessTracker {
    void countSteps(int steps);
}
interface Notifier {
    void showNotification(String appName);
}
class Smartwatch implements Clock, FitnessTracker, Notifier {
    @Override
    public void showTime() {
        System.out.println("Showing current time: 5:20 PM");
    }
    @Override
    public void countSteps(int steps) {
        System.out.println("Steps walked today: " + steps);
    }
    @Override
    public void showNotification(String appName) {
        System.out.println("New notification from " + appName);
    }
}
public class FitnessTrackerDemo {
    public static void main(String[] args) {
        Smartwatch watch = new Smartwatch();
        FitnessTracker tracker = watch;
        tracker.countSteps(6500);
        watch.showTime();
        watch.showNotification("WhatsApp");
    }
}