package inheritance;

public class Animal {
    String name;
    Animal(String name){
        this.name=name;
    }
    void sound(){
        System.out.println("Animal is making sound");
    }
    void eat(){
        System.out.println("Animal is eating");
    }
}
    class dog extends Animal{
        dog(String name){
            super(name);
        }
    @Override
    void sound(){
        System.out.println(name+" is barking");
    }
    }
    class cat extends Animal{
        cat(String name){
            super(name);
        }
        @Override
        void sound(){
            System.out.println(name+" is meowing");
        }
    }
    