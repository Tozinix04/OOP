package Polymorphism;

public class Pisica extends Animal{
    @Override
    public void sound(){
        System.out.println("Miau-miau!");
    }
    public static void main() {
        Animal obj = new Pisica();
        obj.sound();
    }
}