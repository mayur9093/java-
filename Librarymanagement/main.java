package Librarymanagement;
import java.util.*;
public class main {
    public static void main(String[] args) {
        library l = new library();
        Scanner sc = new Scanner(System.in);
        int choice;
        while (true) {
                System.out.println("1.add books");
                System.out.println("2.for viewing the books");
                System.out.println("3.for issuing the book");
                System.out.println("4.for returning the book");
                System.out.println("5.user taken book");
                System.out.println("6.exit");
                choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        System.out.println("enter the book id");
                        int bookId=sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter the number of copies");
                        int numberofCopies=sc.nextInt();
                        sc.nextLine();
                        boolean isPresent = numberofCopies > 0;
                        System.out.println("Enter the book name");
                        String bookname = sc.nextLine();
                        System.out.println("enter the Author name");
                        String authorName = sc.nextLine();
                        l.addBook(bookId, numberofCopies, authorName, bookname, isPresent);
                        break;
                    case 2:
                        l.viewBooks();
                        break;
                    case 3:
                        System.out.println("enter the user name");
                        String userName=sc.nextLine();
                        System.out.println("enter the book id");
                        int bookId1=sc.nextInt();
                        l.issuebook(userName, bookId1);
                        break;
                    case 4:
                        System.out.println("enter the book id");
                        int bookId2=sc.nextInt();
                        l.returnBook(bookId2);
                        break;
                    case 5:
                        l.userview();
                        break;
                    case 6:
                        System.out.println("bye");
                        sc.close();
                        break;
                    default:
                        System.out.println("invalid choice");
                }
        }
    }
}