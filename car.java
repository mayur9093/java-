class Car {
    String colour;
    String brand;
    int price;
    Car(String colour,String brand,int price){
        this.colour=colour;
        this.brand=brand;
        this.price=price;
    }
    public static void main(String[] args) {
        Car c1= new Car("red","Bmw",5000000);
        Car c2= new Car("blue","ferrari",6000000);
       
        System.out.println(c1.colour+" car is running "+c1.brand+"price"+c1.price);
        System.out.println(c2.colour+" car is runnung "+c2.brand+"price"+c2.price);

    }
}


