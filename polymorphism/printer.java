package polymorphism;

public class printer {
    void print(String message){
        System.out.println(message);
    }
    void print(String message,int times){
        for (int i=0;i<times;i++){
            System.out.println(message);
        }
    }
    void print(int number){
        System.out.println(number);
    }
}

