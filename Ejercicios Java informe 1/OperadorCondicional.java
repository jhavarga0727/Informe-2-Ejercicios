public class OperadorCondicional {

    public static void main(String[] args) {
        
 // Operador condicional 

 //Este operador ternario permite devolver valores en función de una expresión
 //lógica ?:

 int a=4;
 int b= a==4 ? a+5 : 6-a;

 // Expresión condicional cuando la variable es falsa.
 System.out.println("El resultado del operador condicional cuando la expresion es verdadera es: ");
 System.out.println(b);

 // Expresión condicional cuando la variable es falsa.
 b= a > 4 ? a*7 : a+8;

 System.out.println("El resultado del operador condicional cuando la expresion es falsa es: ");
 System.out.println(b);

 // Operador de concatenación de cadenas

 //«El operador concatenación + es un operador binario que devuelve una
 //cadena resultado de concatenar las dos cadenas que actúan como operandos. Si
 //solo uno de los operandos es de tipo cadena, el otro operando se convierte
 //implícitamente en tipo cadena».

 System.out.println("El resultado del operador concatenación es: ");

 String saludo= "Hola" + "Alejo";
 System.out.println(saludo);





    }
}