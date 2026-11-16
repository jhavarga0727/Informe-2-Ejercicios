import java.util.Scanner;

public class EjercicioVectores2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] nombres = new String[5];

        char[] caracteres = {
                'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M',
                'N', 'Ñ', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'
        };

        int[] numeros = {
                1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13,
                14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27
        };

        int i = 0;

        System.out.println("INGRESA LOS 5 NOMBRES");
        while (i < nombres.length) {
            System.out.print("Ingresa el nombre " + (i + 1) + ": ");
            nombres[i] = scanner.nextLine().toUpperCase();
            i++;
            // Se agrega el toUpperCase para que pueda reconocer las minisculas tambien.
        }

        int x = 0;
        String nombreAuxiliar = "";

        System.out.println("\\n=== NOMBRES CONVERTIDOS A NÚMEROS ===\"");
        while (x < nombres.length) {

            for (int j = 0; j < nombres[x].length(); j++) {
                for (int k = 0; k < caracteres.length; k++) {
                    if (nombres[x].charAt(j) == caracteres[k]) {
                        nombreAuxiliar = nombreAuxiliar + numeros[k];
                    }

                }

            }

            nombres[x]= nombreAuxiliar;
            System.out.println(nombres[x]);
            nombreAuxiliar="";
            x++;

        }
          scanner.close();
    }

}
