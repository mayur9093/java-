package Studentmanagementsystem;
import java.util.*;
public class Student {
    int roll;
    String name;
    int marks;
    String Address;
    Student(int roll,String name,int marks,String Address){
        this.roll=roll;
        this.name=name;
        this.marks=marks;
        this.Address=Address;
    }
    void display() {
        System.out.println(
            "ID: "    + this.roll    + " | " +
            "Name: "  + this.name  + " | " +
            "Age: "   + this.Address   + " | " +
            "Marks: " + this.marks);
    }
}