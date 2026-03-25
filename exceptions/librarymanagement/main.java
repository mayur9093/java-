package exceptions.librarymanagement;
import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        library lib = new library();
        while (true) {
            System.out.println("\nLibrary CLI");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Display Users");
            System.out.println("6. Check Fines");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");
            String choice = sc.nextLine();
            try {
                switch (choice) {
                    case "1":
                        System.out.print("Book ID: ");
                        int bookId = Integer.parseInt(sc.nextLine());
                        System.out.print("Book Name: ");
                        String bookName = sc.nextLine();
                        System.out.print("Total Copies: ");
                        int total = Integer.parseInt(sc.nextLine());
                        System.out.print("Available Copies: ");
                        int avail = Integer.parseInt(sc.nextLine());
                        lib.addBook(bookId, bookName, total, avail);
                        System.out.println("Book added.");
                        break;
                    case "2":
                        lib.displayBooks();
                        break;
                    case "3":
                        System.out.print("User ID: ");
                        int userId = Integer.parseInt(sc.nextLine());
                        System.out.print("User Name: ");
                        String userName = sc.nextLine();
                        System.out.print("Book ID to issue: ");
                        int issueBookId = Integer.parseInt(sc.nextLine());
                        lib.issueBook(userId, userName, issueBookId);
                        break;
                    case "4":
                        System.out.print("User ID: ");
                        int retUserId = Integer.parseInt(sc.nextLine());
                        System.out.print("User Name: ");
                        String retUserName = sc.nextLine();
                        System.out.print("Book ID to return: ");
                        int retBookId = Integer.parseInt(sc.nextLine());
                        lib.returnBook(retUserId, retUserName, retBookId);
                        System.out.println("Book returned.");
                        break;
                    case "5":
                        lib.userDisplay();
                        break;
                    case "6":
                        lib.fineCheck();
                        break;
                    case "0":
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (InvalidInt | InvalidString | MaxBooks e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number format.");
            }
        }
    }
}
