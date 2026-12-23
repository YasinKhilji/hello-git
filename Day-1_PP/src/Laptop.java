class Laptop {
    String brand;
    int ramGb;
    boolean isOn;

    Laptop(String brand, int ramGb, boolean isOn) {
        this.brand = brand;
        this.ramGb = ramGb;
        this.isOn = isOn;
    }

    Laptop(String brand) {
        this(brand, 16, false);
    }

    void status() {
        System.out.println(isOn ? brand + " (" + ramGb + "GB) is on" : brand + " is off");
    }

    public static void main(String[] args) {
        Laptop l1 = new Laptop("Dell", 16, true);
        Laptop l2 = new Laptop("Lenovo");
        l1.status();
        l2.status();
    }
}