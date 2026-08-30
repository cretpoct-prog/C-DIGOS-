
public class Contdiv {

    public static void main(String[] args) {

        for (int numdiv = 1; numdiv <= 100; numdiv++) {

            if (numdiv % 2 == 0 || numdiv % 3 == 0 || numdiv == 1) {
                System.out.println(numdiv);
            }
        }

    }//fin main
}//fin class
