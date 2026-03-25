package exceptions.librarymanagement;
public class books {
    int bookId;
    String bookName;
    int numberOfcopies;
    int AvailibleCopies;
    books(int bookId, String bookName, int numberOfcopies, int AvailibleCopies) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.numberOfcopies = numberOfcopies;
        this.AvailibleCopies = AvailibleCopies;
    }
    void display(){
        System.out.printf("%-10s %-20s %-15s %-15s%n", "bookId", "bookName", "numberOfcopies", "AvailibleCopies");
        System.out.printf("%-10d %-20s %-15d %-15d%n", bookId, bookName, numberOfcopies, AvailibleCopies);
    }
    
}