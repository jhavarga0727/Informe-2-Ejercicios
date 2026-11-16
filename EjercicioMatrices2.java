public class EjercicioMatrices2 {

    public static void main(String[] args) {
        int[][] numeros = new int[5][4];
        int suma = 0, resta = 0;
        int multiplicacion = 1;
        double division;
        double raiz;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                numeros[i][j] = (int) Math.ceil(Math.random() * 100);
            }
        }

        System.out.println("MATRIZ 5x4");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                suma = suma + numeros[i][j];
                resta = resta - numeros[i][j];
                multiplicacion = multiplicacion * numeros[i][j];
                System.out.print(numeros[i][j] + "\t");
            }
            System.out.println();
        }

        division = multiplicacion / suma;
        raiz = Math.sqrt(suma);

        System.out.println("\n=== RESULTADOS ===");
        System.out.println("La suma es: " + suma);
        System.out.println("La resta es: " + resta);
        System.out.println("La multiplicación es: " + multiplicacion);
        System.out.println("La división es: " + division);
        System.out.println("La raíz cuadrada es: " + raiz);
    }
}
