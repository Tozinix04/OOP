package Abstraction;

// Exemplul unei clase abstracte care are metode abstracte si non-abstracte
abstract class Bicicleta {

    Bicicleta() {
        System.out.println("Bicicleta este creata");
    }

    abstract void run();

    void schimbaViteza() {
        System.out.println("viteza schimbata");
    }
}

// Clasa copil care mosteneste clasa abstracta
class Honda extends Bicicleta {

    void run() {
        System.out.println("merge în siguranță..");
    }
}