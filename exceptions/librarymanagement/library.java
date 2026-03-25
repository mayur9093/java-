package exceptions.librarymanagement;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

class InvalidInt extends Exception {
    InvalidInt(String message) {
        super(message);
    }
}

class InvalidString extends Exception {
    InvalidString(String message) {
        super(message);
    }
}
class MaxBooks extends Exception {
    MaxBooks(String message) {
        super(message);
    }
}
public class library {
    List<books> books = new ArrayList<>();
    List<user> users = new ArrayList<>();
    int userCounter = 1;

    void addBook(int bookId, String bookName, int numberOfCopies, int availableCopies) throws InvalidInt, InvalidString {
        if (bookId <= 0) {
            throw new InvalidInt("Book ID must be positive.");
        }
        if (bookName == null || bookName.trim().isEmpty()) {
            throw new InvalidString("Book name cannot be null or empty.");
        }
        if (numberOfCopies < 0 || availableCopies < 0 || availableCopies > numberOfCopies) {
            throw new InvalidInt("Invalid copy counts.");
        }
        books b = new books(bookId, bookName, numberOfCopies, availableCopies);
        books.add(b);
    }

    void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books found.");
        } else {
            for (books b : books) {
                b.display();
            }
        }
    }
    void issueBook(int userId, String userName, int bookId) throws InvalidInt, InvalidString, MaxBooks {
        if (userId <= 0) {
            throw new InvalidInt("Invalid user ID.");
        }
        if (userName == null || userName.trim().isEmpty()) {
            throw new InvalidString("User name cannot be null or empty.");
        }
        books found = null;
        for (books b : books) {
            if (b.bookId == bookId) {
                found = b;
                break;
            }
        }
        if (found == null) {
            throw new InvalidInt("Book not found.");
        }
        user existingUser = null;
        for (user u : users) {
            if (u.userName.equals(userName)) {
                existingUser = u;
                break;
            }
        }
        if (existingUser != null && existingUser.NumberOfBooks >= 3) {
            throw new MaxBooks("User has reached the maximum limit of 3 books.");
        }
        if (existingUser == null) {
            existingUser = new user(userCounter++, userName, bookId, 0, LocalDate.now(), LocalDate.now().plusDays(10));
            users.add(existingUser);
        }
        if (found.AvailibleCopies <= 0) {
            throw new InvalidInt("No available copies of this book.");
        }
        existingUser.NumberOfBooks++;
        found.AvailibleCopies--;
        System.out.println("Book issued successfully to " + userName);
    }
    void userDisplay(){
        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            for (user u : users) {
                u.display();
            }
        }
    }
    void returnBook(int userId, String userName, int bookId) throws InvalidInt, InvalidString {
        if (userId <= 0) {
            throw new InvalidInt("Invalid user ID.");
        }
        if (userName == null || userName.trim().isEmpty()) {
            throw new InvalidString("User name cannot be null or empty.");
        }
        books found = null;
        for (books b : books) {
            if (b.bookId == bookId) {
                found = b;
                break;
            }
        }
        if (found == null) {
            throw new InvalidInt("Book not found.");
        }
        user existingUser = null;
        for (user u : users) {
            if (u.userId == userId && u.userName.equals(userName)) {
                existingUser = u;
                break;
            }
        }
        if (existingUser == null) {
            throw new InvalidInt("User not found.");
        }
        if (existingUser.bookId != bookId) {
            throw new InvalidInt("User did not issue this book.");
        }
        existingUser.NumberOfBooks--;
        for (books b : books) {
            if (b.bookId == bookId) {
                b.AvailibleCopies++;
                break;
            }
        }
}
void fineCheck(){
    for (user u : users) {
        if (u.returnDate.isBefore(LocalDate.now())) {
            long daysLate = LocalDate.now().toEpochDay() - u.returnDate.toEpochDay();
            int fine = (int) (daysLate * 1);
            System.out.println("User " + u.userName + " is late by " + daysLate + " days. Fine: $" + fine);
        }
    }
}
}