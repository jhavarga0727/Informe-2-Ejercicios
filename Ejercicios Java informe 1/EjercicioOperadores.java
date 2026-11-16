public class EjercicioOperadores{
   public static void main(String [] arg){

     System.out.println("Ejercicio Punto 4: Operadores");

     //Tabla 1 operadores de asignación.
     System.out.println("Operador de Asiganacion (=) ");

     int numero1 =8;
     int numero2 = numero1;

     System.out.println( "A la variable numero2 se le asignó el valor de la variable número1:"+ " "+numero2);

     //Tabla 2 operadores de asignación.

     System.out.println( "La variable numero1 vale:"+ " "+numero1);
     System.out.println( "La variable numero2 vale:"+ " "+numero2);

     //Tabla 3 operadores de aritméticos.

     // El resultado es de tipo long si, al menos, uno de los operandos es de tipo
     // long y ninguno es real (float o double)

     long numero3=8;
     int numero4=13;
     long resta = numero3-numero4;
     System.out.println( "El resultado es"+ " "+resta);
  
     //El resultado es de tipo int si ninguno de los operandos es de tipo long y
     //tampoco es real (float o double).

     int numero5=3;
     int numero6=52;
     int suma = numero5+numero6;
     System.out.println("El resultado es"+" "+suma);

     // El resultado es de tipo double si, al menos, uno de los operandos es de
     //tipo double.

     double numero7=7.6;
     int numero8=4;
     double multiplicacion= numero7*numero8;
     System.out.println("El resultado es "+multiplicacion);

     // El resultado es de tipo float si, al menos, uno de los operandos es de
     //tipo float y ninguno es double.
     
     float numero9=2.3F;
     int numero10=5;
     float division=numero9/numero10;
     System.out.println("El resultado es "+division);


    





   }


}
  