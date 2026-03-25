package exceptions;
import java.util.Scanner;
public class firstjava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
                try{
                    System.out.println("enter two numbers to add");
                    int a=sc.nextInt();
                    int b=sc.nextInt();
                    if(a==0||b==0){
                       break;
                    }
                    int res=a/b;
                    System.out.println(res);
                }
                catch(ArithmeticException e){
                    System.out.println(e.getMessage());
                }
                finally{
                    System.out.println("division done");
                }
        }
        sc.close();
    }
}