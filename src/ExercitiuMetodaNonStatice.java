public class ExercitiuMetodaNonStatice {
    public static void main(String[] args) {
        int j = 5, v = 2 , p = 1;

        //apelearea metodei nestatice
        AiciCreamMetNonStat numeNetNon = new AiciCreamMetNonStat();
        int rezultat = numeNetNon.suma(j,v,p);

        System.out.println("Suma este egala cu " + rezultat);
    }
}
