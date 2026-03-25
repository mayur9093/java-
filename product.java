public class product {
    int price;
    String productname;
    product(int price , String productname){
       this.price =price;
       this.productname=productname;
    }
    void display(){
        System.out.println("Product: " + productname  );
        System.out.println("Price: " + price);
    }
    public static void main(String[] args) {
        product p1= new product(10000, "phone");
        product p2= new product(2000000, "car");
        product p3= new product(500000,"phone");
        p1.display();
        p2.display();
        p3.display();
    }
}