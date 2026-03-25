package polymorphism;
public class Animal {
    void sound() {
        for (int i = 0; i < 10; i++)
            System.out.println("Animal makes sound");
    }
    void sound(int times) {
        for (int i = 0; i < times; i++)
            System.out.println("Animal makes sound");
    }
}
class dog extends Animal{
    @Override
    void sound(){
        System.out.println("barking");
    }
    @Override
    void sound(int times){
        for (int i=0;i<times;i++){
            System.out.println("barking");
        }
    }
}
class cat extends Animal{
    @Override
    void sound(){
        System.out.println("meowing");
    }
    @Override
    void sound(int times){
        System.out.println("meowing");
    }
}