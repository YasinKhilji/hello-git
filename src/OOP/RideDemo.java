package OOP;

abstract class Ride {
    String rider;
    String kind;
    Ride(String rider, String kind) { this.rider = rider; this.kind = kind; }
    abstract int fare();
}

class Cab extends Ride {
    private final int baseFare;
    private final int surge;
    Cab(String rider, int baseFare, int surge) {
        super(rider, "Cab");
        this.baseFare = baseFare;
        this.surge = surge;
    }
    @Override int fare() { return baseFare + surge; }
}

class Auto extends Ride {
    private final int km;
    private final int perKm;
    Auto(String rider, int km, int perKm) {
        super(rider, "Auto");
        this.km = km;
        this.perKm = perKm;
    }
    @Override int fare() { return km * perKm; }
}

public class RideDemo {
    public static void main(String[] args) {
        Ride[] rides = { new Cab("Yasin", 120, 40), new Auto("Dii", 8, 18) };
        for (Ride r : rides) System.out.printf("%s (%s) fare: Rs %d%n", r.rider, r.kind, r.fare());
    }
}