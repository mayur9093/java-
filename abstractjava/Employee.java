package abstractjava;
abstract class Employee {
    String Name;
    Employee(String Name){
        this.Name=Name;
    }
    abstract void work();
}
class Developer extends  Employee{
    Developer(String Name){
        super(Name);
    }
    @Override
    void work(){
        System.out.println("working");
    }
}
class Designer extends Employee{
    Designer(String Name){
        super(Name);
    }
    @Override
    void work(){
        System.out.println("not Working");
    }
}