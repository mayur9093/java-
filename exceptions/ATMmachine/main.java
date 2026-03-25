package exceptions.ATMmachine;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        machine m = new machine();
        while (true) {
            System.out.println("Atm");
            System.out.println("1 withdraw");
            System.out.println("2. checkbalance");
            System.out.println("3. exit");
            System.out.println("enter choice");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 3) {
                System.out.println("Thank you for using ATM. Goodbye!");
                break;
            }
            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter user ID: ");
                        int userId = sc.nextInt();
                        System.out.print("Enter PIN: ");
                        int pin = sc.nextInt();
                        System.out.print("Enter amount to withdraw: ");
                        int amount = sc.nextInt();
                        sc.nextLine();
                        m.withdraw(userId, pin, amount);
                        System.out.println("Withdrawal successful.");
                        break;
                    case 2:
                        System.out.print("Enter user ID: ");
                        int uid = sc.nextInt();
                        sc.nextLine();
                        m.checkbaance(uid);
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            } catch (InvalidPinException | InsufficientBalanceException | DailyLimitExceededException | AccountBlockedException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
    }
}