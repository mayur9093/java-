package projectoops;
public class main {
    public static void main(String[] args) {
        //person p1= new person("Mayur");
        //p1.display();
        //int [] marks= {100,95,89};
        //Student s1 = new Student("Mayur","A+",marks);
        //s1.display();
        //teacher t1= new teacher("Mayur", "javadeveloper", 1000000);
        //t1.display();
        pizza p1 = new pizza(10, "large", 1000);
        Burger B1 = new Burger(true, "large", 1000);
        drink d1= new drink(10, "large", true);
        p1.display();
        B1.display();
        d1.display();
    }
}