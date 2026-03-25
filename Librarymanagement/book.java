package Librarymanagement;
public class book {
    int bookId;
    int numberofCopies;
    String AutherName;
    String bookName;
    boolean isPresent;
    book(int bookId,int numberofCopies,String AutherName, String bookName,boolean isPresent){
        this.bookId=bookId;
        this.numberofCopies=numberofCopies;
        this.AutherName=AutherName;
        this.bookName=bookName;
        this.isPresent=isPresent;
    }
    void display(){
        System.out.printf("%-10s %-15s %-20s %-10s %-15s%n", "Book id", "Author", "Book name", "Available", "Copies");
        System.out.printf("%-10d %-15s %-20s %-10s %-15d%n", bookId, AutherName, bookName, isPresent, numberofCopies);
    }
}