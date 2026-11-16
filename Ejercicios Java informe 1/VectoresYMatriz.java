
import java.util.Arrays;
public class VectoresYMatriz{
  public static void main(String [] arg){

   //Vector - Arreglo.

   // Se emplea para almacenar un grupo de datos del mismo tipo.


   System.out.println("Forma 1 de Vector:");
    
   int vectorNumeros1[] = new int [10];

   System.out.println("Forma 2 de Vector:");

   int []vectorNumeros2 = new int [10];

   System.out.println("Forma 3 de Vector:");

   int[] vectorNumeros3 = new int [10];

   System.out.println("Forma 4 de Vector:");

   int vectorNumeros4[];

   System.out.println("Forma 5 de Vector:");

   int vectorNumeros5[] = {};

   System.out.println("Forma 6 de Vector:");


   int vectorNumeros6[] = {9,8,7,6,5,4,3,2,1,0};

   System.out.println(Arrays.toString(vectorNumeros6));

   System.out.println("Forma 7 de Vector:");

   int vectorNumeros7[] = new int [] {9,8,7,6,5,4,3,2,1,0};

   System.out.println(Arrays.toString(vectorNumeros7));
   
   //Matriz

   // Se emplea para almacenar un grupo de datos del mismo tipo
   // de forma bidimensional basados en [x],[y]

   System.out.println("Forma 1 de Matriz:");

   int matrizNumeros[][] = new int[4][5];

   System.out.println(Arrays.deepToString(matrizNumeros));

   System.out.println("Forma 2 de Matriz:");

   int [][]matrizNumeros2 = new int[4][5];

   System.out.println("Forma 3 de Matriz:");

   int[][] matrizNumeros3 = new int[4][5];

   System.out.println("Forma 4 de Matriz:");

   int matrizNumeros4[][];

   System.out.println("Forma 5 de Matriz:");

   int matrizNumeros5[][] = {};

   System.out.println("Forma 6 de Matriz:");

   int matrizNumeros6[][] = {{1,2},{3,9}};

   System.out.println("Forma 7 de Matriz:");

  int matrizNumeros7[][] = new int[][]{{6,2},{2,7}};

 















   }


}