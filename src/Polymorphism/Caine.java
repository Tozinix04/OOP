package Polymorphism;

public class Caine extends Animal{
    @Override
    public void sound(){
        System.out.println("Ham-ham!");
    }
    public static void main() {
        Animal obj = new Caine();
        obj.sound();
    }
}