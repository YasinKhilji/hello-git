package OOP;

class FuelTank {
    private int liters = 20;
    private final int capacity = 50;

    public void refuel(int amount) {
        if (amount > 0 && liters + amount <= capacity) liters += amount;
        else System.out.println("Invalid refuel");
    }

    public void use(int amount) {
        if (amount > 0 && amount <= liters) liters -= amount;
        else System.out.println("Invalid usage");
    }

    public int checkFuel() {
        return liters;
    }
}

class FuelApp {
    public static void main(String[] args) {
        FuelTank f = new FuelTank();
        System.out.println("Fuel before refuel: " + f.checkFuel());
        f.refuel(15);
        System.out.println("Fuel after refuel: " + f.checkFuel());
        f.use(5);
        System.out.println("Total Fuel: " + f.checkFuel());
    }
}