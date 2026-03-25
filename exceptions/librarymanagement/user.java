package exceptions.librarymanagement;

import java.time.LocalDate;

public class user {
    int userId;
    String userName;
    int bookId;
    int NumberOfBooks;
    LocalDate todayDate;
    LocalDate returnDate;
    user(int userId,String userName,int bookId,int NumberOfBooks,LocalDate todayDate,LocalDate returnDate){
        this.userId=userId;
        this.userName=userName;
        this.bookId=bookId;
        this.NumberOfBooks=NumberOfBooks;
        this.todayDate=todayDate;
        this.returnDate=returnDate ;
    }
    void display(){             
        System.out.printf("%-10s %-15s %-10s %-15s %-15s%n", "userId", "userName", "bookId", "todayDate", "returnDate");
        System.out.printf("%-10d %-15s %-10s %-15s %-15s%n", userId, userName, bookId, todayDate, returnDate);
    }
}