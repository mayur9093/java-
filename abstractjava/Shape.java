package abstractjava;
abstract class Shape {
    abstract double area();
    void display(){
        System.out.println(area()+" area");
    }
}
class Circle extends Shape {
    private int radius;
    Circle(int radius){
        this.radius=radius;
    }
        double area(){
        return 3.14*radius*radius;
    }
}
class rectangel extends Shape{
    int length;
    int width;
    rectangel(int length,int width){
        this.length=length;
        this.width=width;
    }
    double area(){
        return length*width;
    }
}