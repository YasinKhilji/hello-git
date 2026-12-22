package OOP;

class Area {
    int calc(int side) { return side * side; }
    int calc(int l, int b) { return l * b; }
    double calc(double r) { return 3.14 * r * r; }
}

public class AreaDemo {
    public static void main(String[] args) {
        Area a = new Area();
        System.out.println("Square area "+a.calc(4));
        System.out.println("reactangle area "+a.calc(4, 5));
        System.out.println("circle area "+a.calc(3.0));
    }
}