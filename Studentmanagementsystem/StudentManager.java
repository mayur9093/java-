package Studentmanagementsystem;
import java.util.ArrayList;
class InvalidGradeException extends Exception{
    InvalidGradeException(String message){
        super(message);
    }
}
class emptyname extends Exception{
    emptyname(String message){
        super(message);
    }
}
class ageristrictions extends Exception{
    ageristrictions(String message){
        super(message);
    }
}
public class StudentManager {
    ArrayList<Student> list= new ArrayList<>();
    int couter=1;
    void addStudent(String name,int marks,String Address) throws emptyname,InvalidGradeException{
    Student s = new Student(couter++, name, marks, Address);
    if(name.isEmpty()){
        throw new emptyname("name cannot be empty");
    }
    if(marks >100||marks<0){
        throw new InvalidGradeException("marks should be in range 0 t 100");
    }
        list.add(s);
        System.out.println("Student added"+s.roll);
    }
    void viewAll(){
        if (list.isEmpty()){
            System.out.println(" no  students found");
            return;
        }
        for (Student s: list){
            s.display();
        }
    }
    void searchById(int roll){
        for (Student s: list){
            if(s.roll==roll){
                System.out.println("Student found");
                s.display();
                return;
            }
        }
        System.out.println("Student not found");
    }
    void updateMarks(int roll,int marks){
        for (Student s: list){
            if(s.roll==roll){
                s.marks=marks;
                System.out.println("marks updated");
                return;
            }
        }
        System.out.println("student not found");
    }
    void deleteStudent(int roll){
        for(int i = 0; i < list.size(); i++){
            if(list.get(i).roll == roll){
                list.remove(i);
                System.out.println("Student removed");
                return;
            }
        }
        System.out.println("❌ Student Not Found!");
    }
}