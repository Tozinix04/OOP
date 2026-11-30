package Abstraction;

// Cream o alta clasa care va chema metodele abstracte si non-abstracte
class Abstraction {

    public static void main(String args[]) {

        Bicicleta obj = new Honda();

        obj.run();
        obj.schimbaViteza();
    }
}
