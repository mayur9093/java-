package copyconstructors;
public class basic {
    int rollNol;
    String name;
    float gpa;
    basic(int rollNol,String name, float gpa ){
        this.rollNol=rollNol;
        this.name=name;
        this.gpa=gpa;
    }
    basic(basic b1){
        this.rollNol=b1.rollNol;
        this.name=b1.name;
        this.gpa=b1.gpa;
    }
    void display(){
        System.out.println("Roll No: " + this.rollNol + ", Name: " + this.name + ", GPA: " + this.gpa);
    }
}
class student {
    public static void main(String[] args) {
        basic b1= new basic( 1,"Mayur",8.7f);
        basic b2= new basic(b1);
        b1.display();
        b2.display();
        b2.name="sunny";
        b2.gpa=6.7f;
        b2.rollNol=2;
        b1.display();
        b2.display();
    }
}