package inheritance;

public class main {
    public static void main(String[] args) {
        //car c1= new car(4, "BMW", 120);
        //c1.display();
        //Animal a1= new Animal("tommy");
        //a1.sound();
        //dog d1= new dog("tommy");
        //d1.sound();
        //d1.eat();
        //cat c1= new cat("tommy");
        //c1.sound();
        //c1.eat();
        employee e1= new employee(101, "Mayur", 1000000);
        e1.display();
        manager m1= new manager("SDE", 101, 1000000, "Mayur");
        m1.display();
        intern i1= new intern(101, 100000, 6, "Mayur");
        i1.display();
    }

}