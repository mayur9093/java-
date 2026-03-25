package copyconstructors;

public class employee {
    int empId;
    String name;
    int salary[];
    employee(int empId, String name, int []salary){
        this.empId=empId;
        this.name=name;
        this.salary= new int [salary.length];
        for (int i=0;i<salary.length;i++){
            this.salary[i]=salary[i];
        }
    }
    employee(employee e1) {
        this.empId = e1.empId;
        this.name = e1.name;
        this.salary = new int[e1.salary.length];
        for (int i = 0; i < e1.salary.length; i++) {
            this.salary[i] = e1.salary[i];
        }
    }
    void display(){
        System.out.println(this.empId+ " "+this.name);
        for(int m: salary){
            System.out.print(m+" ");
        }
        System.out.println();
    }
    }