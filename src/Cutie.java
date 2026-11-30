public class Cutie {

    double latime;
    double inaltime;
    double adancime;

    // Constructorul pentru Cutie
    Cutie() {
        System.out.println("Constructia obiectului Cutie");

        latime = 10;
        inaltime = 10;
        adancime = 10;
    }

    // Calculam si returnam volumul cutiei
    double volum() {
        return latime * inaltime * adancime;
    }
}