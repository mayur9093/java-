package exceptions;
import java.util.Scanner;
public class indexexceptions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
        while (true) {
            try{
                 System.out.println("enter the number to add the elemen in array : ");
            int a=sc.nextInt();
            int b=sc.nextInt();
            arr[a]=b;
            if(a<0){
                System.out.println("cannot add at index "+a);
                break;
            }
            }
            catch(ArithmeticException e) {
                System.out.println(e.getMessage());
            }
           catch(Exception e){
            System.out.println("enter integer not String");
            System.out.println(e.getMessage());
           }
           finally{
            System.out.println("array operatins done");
           }
           for(int n:arr){
            System.out.println(n);
           }
        }
        sc.close();
    }
}
