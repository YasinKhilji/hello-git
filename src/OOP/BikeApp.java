
package OOP;

class Vehicle {
    void start() {
        System.out.println("Starting engine...");
    }

    void brake() {
        System.out.println("Applying brakes");
    }
}

class Bike extends Vehicle {
    String model = "Classic 350";
    int cc = 350;

    void rev() {
        System.out.println(model + " revs up");
    }

    void showDetails() {
        System.out.println("Bike details...");
        System.out.println("Model: " + model);
        System.out.println("Engine: " + cc + "cc");
    }
}

public class BikeApp {
    public static void main(String[] args) {
        Bike b = new Bike();
        b.start();
        b.rev();
        b.showDetails();
        b.brake();
    }
}