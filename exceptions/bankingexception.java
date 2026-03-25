package exceptions;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
class InsufficientFundsException extends Exception {
    InsufficientFundsException(String message) {
        super(message);
    }
}
class InvalidAmountException extends Exception {
    InvalidAmountException(String message) {
        super(message);
    }
}
public class bankingexception {
    int accno;
    private int balance;
    bankingexception(int accno, int balance) {
        this.accno   = accno;
        this.balance = balance;
    }
    void display() {
        System.out.println("AccNo: " + accno + " | Balance: " + balance);
    }
    void deposit(int amount) throws InvalidAmountException {
        if (amount < 0) {
            throw new InvalidAmountException("❌ Invalid amount: " + amount);
        }
        balance += amount;
        System.out.println("✅ Deposited: " + amount + " | Balance: " + balance);
    }
    void withdraw(int amount) throws InsufficientFundsException, InvalidAmountException {
        if (amount < 0) {
            throw new InvalidAmountException("❌ Invalid amount!");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("❌ Insufficient balance: " + balance);
        }
        balance -= amount;
        System.out.println("✅ Withdrawn: " + amount + " | Balance: " + balance);
    }
    void checkBalance() {
        System.out.println("Balance: " + balance);
    }

    // ✅ find account from list
    static bankingexception findAccount(List<bankingexception> bank, int accno) {
        for (bankingexception b : bank) {
            if (b.accno == accno) return b;
        }
        return null;
    }

    public static void main(String[] args) {
        List<bankingexception> bank = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        // pre-add accounts
        bank.add(new bankingexception(101, 5000));
        bank.add(new bankingexception(102, 3000));

        while (true) {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            try {
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Account number: ");
                        int depAccno = sc.nextInt();
                        System.out.print("Amount: ");
                        int depAmount = sc.nextInt();

                        // ✅ find existing account!
                        bankingexception depAcc = findAccount(bank, depAccno);
                        if (depAcc == null) {
                            System.out.println("❌ Account not found!");
                        } else {
                            depAcc.deposit(depAmount);
                        }
                        break; // ✅

                    case 2:
                        System.out.print("Account number: ");
                        int witAccno = sc.nextInt();
                        System.out.print("Amount: ");
                        int witAmount = sc.nextInt();

                        // ✅ find existing account!
                        bankingexception witAcc = findAccount(bank, witAccno);
                        if (witAcc == null) {
                            System.out.println("❌ Account not found!");
                        } else {
                            witAcc.withdraw(witAmount);
                        }
                        break; // ✅

                    case 3:
                        System.out.print("Account number: ");
                        int balAccno = sc.nextInt();

                        // ✅ find existing account!
                        bankingexception balAcc = findAccount(bank, balAccno);
                        if (balAcc == null) {
                            System.out.println("❌ Account not found!");
                        } else {
                            balAcc.checkBalance();
                        }
                        break; // ✅

                    case 0:
                        System.out.println("Goodbye!");
                        sc.close();
                        return;

                    default:
                        System.out.println("❌ Invalid choice!");
                        break;
                }

            } catch (InsufficientFundsException e) {
                System.out.println(e.getMessage());
            } catch (InvalidAmountException e) {
                System.out.println(e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("❌ Numbers only!");
                sc.nextLine();
            } finally {
                System.out.println("--- operation done ---");
            }
        }
    }
}
