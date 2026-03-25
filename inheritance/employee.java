package inheritance;

public class employee {
    int empId; 
    String name;
    double salary;
    employee(int empId, String name, double salary){
        this.empId=empId;
        this.name=name;
        this.salary=salary;

    }
   void display(){
    System.out.println(empId+" "+name+" "+salary);
   } 
}
class manager extends employee{
    String department;
    manager(String department,int empId,double salary, String name){
        super(empId,name,salary);
        this.department=department;
    }
    @Override
    void display(){
        System.out.println(department+" "+empId+" "+salary+" "+name);

    }
}
class intern extends employee{
    int duration;
    intern(int empId,double salary, int duration, String name){
        super(empId, name, salary);
        this.duration=duration;
    }
    @Override
    void display(){
        System.out.println(empId+" "+ salary+" "+ name+" "+duration);
    }
}