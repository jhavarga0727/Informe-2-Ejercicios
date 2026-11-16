public class EjercicioMatrices {
    public static void main(String[] args) {
        
        int[][] numeros = new int[5][4];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                numeros[i][j] = (int) Math.ceil(Math.random() * 100);
            }
        }

        System.out.println(" MATRIZ 5x4 ");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(numeros[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
   

