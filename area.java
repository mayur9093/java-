public class area {
    int length;
    int breadth;
    int result;
    area(int length,int breadth){
        result=length*breadth;
    }
    public static void main(String[] args) {
        area a1= new area(10, 10);
        area a2= new area(100, 10);
        System.out.println(a1.result);
        System.out.println(a2.result);
    }
}
