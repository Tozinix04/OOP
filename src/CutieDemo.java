public class CutieDemo {
    public static void main(String[] args) {

        // Declaram, alocam si initializam obiecte ale clasei Cutie

        Cutie cutiaMea1 = new Cutie();
        Cutie cutiaMea2 = new Cutie();
        System.out.println(cutiaMea1.inaltime);
        double volum;

        // Returnam volumul primei cutii
        volum = cutiaMea1.volum();
        System.out.println("Volumul primei cutii este " + volum);

        // Volumul la a doua cutie
        volum = cutiaMea2.volum();
        System.out.println("Volumul la a doua cutie este " + volum);
    }
}
/*


public class CutieDemo {
    public static void main() {
        Cutie cutiaMea1 = new Cutie(10, 20, 15);
        Cutie cutiaMea2 = new Cutie(3, 6, 9);

        double volum;
        volum = cutiaMea1.volum();
        System.out.println("Volumul c1 = " + volum);
        volum = cutiaMea2.volum();
        System.out.println("Volumul c2 = " + volum);
    }
}

 */