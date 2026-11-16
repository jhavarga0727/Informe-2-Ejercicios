import java.util.Scanner;

public class Asteroides {

    public static void main(String[] args) {
      
    Scanner scan = new Scanner(System.in);

    System.out.println("Ingresa el Nombre del Asteroide" );

    String NOMBRE_ASTEROIDES = scan.next();

    System.out.println("Ingresa el Numero del Asteroide" );

    int NUMERO_ASTEROIDES= scan.nextInt();

    System.out.println("Los "+ NUMERO_ASTEROIDES + " asteroides " + NOMBRE_ASTEROIDES + " marcaen del cielo");



    }
}