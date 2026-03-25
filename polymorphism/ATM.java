package polymorphism;
public class ATM {
    private int balance = 10000;
    ATM(int balance) {
        this.balance = balance;
    }
    void withdraw(int amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Your remaining balance: " + balance);
        }
    }
    void withdraw(int amount, String currency) {
        if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Your remaining balance: " + balance + " Currency type: " + currency);
        }
    }
    void withdraw(int amount, String currency, boolean receipt) {
        if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Your remaining balance: " + balance + " Currency type: " + currency);
        }
        if (receipt) {
            System.out.println(amount + " " + currency);
        }
    }
}