public class employee {
    int id;
    String name;
    float Salary;
    employee(int id,String name,float Salary){
        this.id=id;
        this.name=name;
        this.Salary=Salary;
    }
    public static void main(String[] args){
        employee e1= new employee(1,"mayur",200000.45f);
        System.out.println(e1.toString());
        System.out.println(e1.id+" "+e1.name+" "+e1.Salary);
    }
}