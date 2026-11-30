public class AiciCreamMetStat {

    //metoda statica

    public static int suma(int a, int b, int c) {
        return a + b + c;
    }

    public class ExercitiuMetodeStatice {

        public static void metodaMeaStatica() {
            System.out.println("Sunt executat de o metoda statica.");
        }

        public static void main(String[] args) {
            int j = 5, v = 2, p = 1;

            //apelerea metodei statice
            int rezultat = AiciCreamMetStat.suma(j, v, p);

            System.out.println("Suma este egala cu " + rezultat);
        }
    }
}
