package ErrorsExceptions;

import java.util.*;

public class InputMismatchException {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        boolean continueInput = true;

        do {
            try {
                System.out.println("Introduceti un număr întreg:");
                int number = input.nextInt();

                // Afisăm rezultatul
                System.out.println("Numărul introdus este " + number);

                continueInput = false;

            } catch (java.util.InputMismatchException ex) {

                System.out.println("Încercați din nou. (" +
                        "Introducere incorectă: este necesar" +
                        " un număr întreg)");

                input.nextLine(); // Înlăturăm ceea ce am introdus
            }

        } while (continueInput);
    }
}
