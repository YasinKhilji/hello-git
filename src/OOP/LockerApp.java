package OOP;

class Locker {
    private int money = 50000;

    public void deposit(int amount) {
        if (amount > 0) {
            money = money + amount;
        }
    }

    public void withdraw(int amount) {
        if (amount > 0 && amount <= money) {
            money = money - amount;
        } else {
            System.out.println("Invalid withdrawal");
        }
    }

    public int checkBalance() {
        return money;
    }
}

class LockerApp {
    public static void main(String[] args) {
        Locker l = new Locker();
        System.out.println("Balaance before deposit "+l.checkBalance());
        l.deposit(5000);
        System.out.println("Balaance after deposit "+l.checkBalance());
        l.withdraw(500);

        System.out.println(" Final Balance: " + l.checkBalance());
    }
}