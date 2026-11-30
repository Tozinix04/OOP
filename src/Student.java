import java.util.Scanner;

public class Student {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Intrare in program...");

        System.out.print("Introducere facultate (Matematica/Informatica) : ");
        String facultate = scanner.nextLine();


        if (facultate.equalsIgnoreCase("Matematica") ||
                facultate.equalsIgnoreCase("Informatica")) {

            System.out.println("A fost aleasa Facultatea " + facultate);

        } else {
            System.out.println("Asa facultate nu exista!!");
            return;
        }
        System.out.println("---------------------------------");
        System.out.print("Doriti sa introduceti studenti noi ? (Da/Nu): ");
        String raspuns = scanner.nextLine();
        System.out.println("---------------------------------");

        if (raspuns.equalsIgnoreCase("Da")) {

            System.out.print("Creati numele grupei noi : ");
            String grupa = scanner.nextLine();
            System.out.println("---------------------------------");

            System.out.println("Introducerea studentilor grupei = " + grupa);
            System.out.println("---------------------------------");

            System.out.print("Introduceti numele studentului : ");
            String nume = scanner.nextLine();
            System.out.println("---------------------------------");

            System.out.print("Introduceti anul nasterii studentului : ");
            int anulNasterii = scanner.nextInt();
            System.out.println("---------------------------------");

            int varsta = 2026 - anulNasterii;

            System.out.println("Student: " + nume + ", Varsta: " + varsta + " ani");
            System.out.println("---------------------------------");

            scanner.nextLine();

            System.out.print("Introduceti specialitatea (Algebra/Geometrie/Calcul_Integral): ");
            String specialitate = scanner.nextLine();

            if (specialitate.equalsIgnoreCase("Algebra") ||
                    specialitate.equalsIgnoreCase("Geometrie") ||
                    specialitate.equalsIgnoreCase("Calcul_Integral")) {

                System.out.println("A fost aleasa specialitatea " + specialitate);

            } else {
                System.out.println("Asa specialitate nu exista!");
                return;
            }
            System.out.println("---------------------------------");
            System.out.print("Introduceti nota test1 : ");
            double test1 = scanner.nextDouble();

            System.out.print("Introduceti nota test2 : ");
            double test2 = scanner.nextDouble();

            System.out.print("Introduceti nota examen : ");
            double examen = scanner.nextDouble();

            double media = (test1 + test2 + examen) / 3;

            System.out.println("---------------------------------");
            System.out.println("Media aritmetica: " + media);

            if (media > 9) {
                System.out.println("Esti promovat!");
            } else {
                System.out.println("Nu ati trecut cu brio, incercati in semestrul urmator.");
            }

        } else if (raspuns.equalsIgnoreCase("Nu")) {
            System.out.println("Nu vor fi introdusi studenti noi");
        } else {
            System.out.println("Optiune invalida!");
        }
        System.out.println("---------------------------------");
        System.out.println("Iesire din program...");

        scanner.close();
    }
}