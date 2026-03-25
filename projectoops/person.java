package projectoops;
public class person {
    String name;
    person(String name){
        this.name=name;
    }
    void display(){
        System.out.println(name);
    }
}
class Student extends person {
    String grade;
    int marks[];
    Student(String name,String grade, int marks[]){
        super(name);
        this.marks=marks;
        this.grade=grade;
    }
    int totalmarks(){
        int total=0;
        for (int i=0;i<marks.length;i++){
            total+=marks[i];
        }
        return total;
    }
    double average(){
        return (double)totalmarks()/marks.length;
    }
    @Override
    void  display(){
        super.display();
        System.out.println(grade+""+average());
    }
}
class teacher extends person{
    String subject;
    int salary;
    teacher(String name ,String subject, int salary){
        super(name);
        this.subject=subject;
        this.salary=salary;
    }
    @Override
    void display(){
        super.display();;
        System.out.println(subject+" "+salary);
    }
}