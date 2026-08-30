
import java.util.Scanner;

public class Iva {

    public static void main(String[] args) {

        System.out.println(" ingrese el precio del producto ");

        Scanner scanner = new Scanner(System.in);
        int precio = Integer.parseInt(scanner.nextLine());

        final double Iva = 0.21; //el final es una constante (algo fijo)

        double precioF = precio + (precio * Iva);

        System.out.println(" el precio final es: $ " + precioF);

    }//fin main
}//fin class
