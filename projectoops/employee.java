package projectoops;
abstract class employee {
    String name;
    double salary;
    employee(String name,double salary){
        this.name=name;
        this.salary=salary;
    }
    void generatePayslip(){
        System.out.println(name+" "+salary);
    }
    abstract double calculateSalary();
}
class FullTimeEmployee extends employee{
    int bonus;
    FullTimeEmployee(double salary,String name,int bonus){
        super(name,salary);
        this.bonus=bonus;
    }
    double calculateSalary(){
        return salary+bonus;
    }
    @Override
    void generatePayslip(){
        super.generatePayslip();
        System.out.println("total salary including bonus"+calculateSalary());
    }
}
class PartTimeEmployee extends employee{
    int hours;
    PartTimeEmployee(String name,double salary,int hours){
        super(name,salary);
        this.hours=hours;
    }
    double calculateSalary(){
        return hours*salary;
    }
    @Override
    void generatePayslip(){
        super.generatePayslip();
        System.out.println(calculateSalary());
    }
}
class intern extends employee{
    double stipend;
    intern(String name,double salary,double stipend){
        super(name, salary);
        this.stipend=stipend;
    }
    double calculateSalary(){
        return stipend;
    }
    @Override
    void generatePayslip(){
        System.out.println(calculateSalary());
    }
}