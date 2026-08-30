import java.util.Scanner;

public class Divisible{
    public static void main(String[] args) {

        System.out.println(" Ingrese un número: ");

        Scanner scanner = new Scanner(System.in);
        int num= Integer.parseInt(scanner.nextLine());

        if(num %2 == 0){

            System.out.println(" El número ingresado es divisible ");

        }

        else{

            System.out.println(" El número ingresado no es divisible");
        }

    }//fin main
}//fin class