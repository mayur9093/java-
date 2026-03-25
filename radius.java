public class radius {
    int r;
    int cons;
    double result;
    radius(int r){
        result = 3.14 * r * r;
    }
    public static void main(String[] args) {
        radius r1= new radius(10);
        System.out.println(r1.result);
    }
}