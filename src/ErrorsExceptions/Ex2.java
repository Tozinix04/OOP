package ErrorsExceptions;

import java.util.Scanner;

public class Ex2 {
    public static void main() {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter 2 integers: ");
        int nr1 = input.nextInt();
        int nr2 = input.nextInt();

        if(nr2 != 0){
            System.out.println(nr1 + "/" + nr2 + " este " + nr1 / nr2);
        }else {
            System.out.println("Impartitorul / divizorul nu poate fi 0.");
        }
    }
}
