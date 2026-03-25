package inheritance;

public class extend {
    public static void main(String[]args){
        fish shark= new fish();
        shark.colour="blue";
        shark.eat();
        animal a1= new animal();
        a1.colour="blue";
        a1.eat();

    }
}
class animal{
    String colour;
    void eat(){
        System.out.println("eating"+" "+colour);
    }
    }
class fish extends animal {
        @Override
        void eat(){
            // call parent method to keep original behavior
            System.out.println("swimming");
        }
    }