package polymorphism;

public class student {
    int age;
    String name;
    String course;
    student(String name){
        this.name="mayur";
        this.age=0;
        this.course="N/A";
    }
    student(String name,int age){
        this.name=name;
        this.age=age;
        this.course="N/A";
    }
    student(String name,int age,String course){
        this.name=name;
        this.age=age;
        this.course=course;
    }
    void display(){
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
        System.out.println("Course: " + this.course);
    }

}