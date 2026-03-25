package Librarymanagement;
import java.util.ArrayList;
public class library {
    ArrayList<book> books = new ArrayList<>();
    ArrayList<user> users= new ArrayList<>();
    void addBook(int bookId,int numberofCopies,String AuthorName,String bookName,Boolean ispresent){
        book b= new book(bookId,numberofCopies, AuthorName, bookName, ispresent);
        books.add(b);
        System.out.println("book added to the library"+b.bookName);
    }
    void viewBooks(){
        if(books.isEmpty()){
            System.out.println("not books found");
        }
        else{
        for(book b:books){
            b.display();
        }
    }
    }
    void issuebook(String userName, int bookId){
        if(books.isEmpty()){
            System.out.println("no Books found");
        }
        for (book b:books){
        if(b.bookId == bookId){
    if(b.numberofCopies == 0){
        b.isPresent=false;
        System.out.println("No more copies available");
        return;
    }
    b.numberofCopies--;
    users.add(new user(userName, bookId));
    return;
}
        }
    }
    void returnBook(int bookId){
        for(book b:books){
            if(b.bookId==bookId){
                users.remove(bookId);
                b.numberofCopies++;
                b.isPresent=true;
                System.out.println("book added to the books");
                return;
            }
        }
        System.out.println("book not found");
    }
    void userview(){
        if(users.isEmpty()){
            System.out.println("no users");
        }
        for(user u:users){
           u.display();
        }
    }
}