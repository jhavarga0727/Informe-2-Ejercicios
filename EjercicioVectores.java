import java.util.Scanner;

public class EjercicioVectores {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double notas[] = new double[5];
        int porcentajes[] = { 20, 10, 30, 20, 20 };
        double promedio = 0;

        System.out.println("Ingrese las 5 notas del estudiante");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Ingrese la nota: " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();

        }

        for (int i = 0; i < notas.length; i++) {
            promedio = (notas[i] * porcentajes[i] / 100.0) + promedio;
        }

        System.out.println("Promedio final " + Math.round(promedio));

        scanner.close();

    }

}
