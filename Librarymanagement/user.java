package Librarymanagement;
import java.util.Date;;
public class user  {
    String userName;
    int bookId;
    float issuedDate;
    
    user(String userName, int bookId,float issuedDate){
        this.userName=userName;
        this.bookId=bookId;
        this.issuedDate=new Date();
        
    }
    void display(){
        System.out.println("User Name\tBook ID");
        System.out.println("---------\t-------");
        System.out.println(userName + "\t\t" + bookId);
    }
}
