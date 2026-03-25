package exceptions;
import java.util.InputMismatchException;
import java.util.Scanner;
public class inputmissmatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try{
        System.out.println("enter two numsbes to multiply the (if want to exit enter 0");
        int a = sc.nextInt();
        int b = sc.nextInt();
        if(a==0||b==0){
            System.out.println("good bye");
            break;
        }
            int res = handeling.handel(a, b);
            System.out.println(res);
        }
        catch(InputMismatchException e){
            System.out.println(e.getMessage());
            sc.nextLine();
        }
        finally{
            System.out.println("operations done");
        }
    }
    sc.close();
    }
}
class handeling {
    public static int handel(int a, int b) {
            if(a<0||b<0){
                System.out.println("enter valid number");
                return -1;
            }
            int res= a*b;
            return res;
    }
}
