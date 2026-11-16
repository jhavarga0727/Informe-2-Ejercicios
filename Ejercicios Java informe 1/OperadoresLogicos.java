public class OperadoresLogicos {

    public static void main(String[] args) {
        
 // Realizan operaciones sobre datos booleanos y tienen como resultado un
 //valor booleano».

 // Operador lógico de negación !

 boolean negacion = !false;

 System.out.println("El resultado del operador lógico de Negación es: ");
 System.out.println(negacion);

 // Operador lógico de suma lógica |

 boolean sumaLogica = true | false;
 boolean sumaLogica2 = (10==10) | (10<9);
 
 System.out.println("El resultado del operador lógico de Suma lógica es: ");
 System.out.println(sumaLogica);
 System.out.println(sumaLogica2);

 // Operador lógico de suma lógica exclusiva ^

 boolean sumaLogicaExclusiva = (5==5) ^ (5<4);

 System.out.println("El resultado del operador lógico de Suma lógica exclusiva es: ");
 System.out.println(sumaLogicaExclusiva);

 // Operador lógico de producto lógico (binario) &
 
 boolean productoLogico= (5==5) & (5<4);

 System.out.println("El resultado del operador lógico de producto lógico es: ");
 System.out.println(productoLogico);

 // Operador lógico de suma lógica cortocircuito ||

  boolean sumaLogicaCortocircuito = true || false;

 System.out.println("El resultado del operador lógico de suma lógica cortocircuito es: ");
 System.out.println(sumaLogicaCortocircuito);

 // Operador lógico de producto  lógico cortocircuito &&

 boolean productoLogicoCortocircuito = (5==5) && (5<4);

 System.out.println("El resultado del operador lógico de producto lógico cortocircuito es: ");
 System.out.println(productoLogicoCortocircuito);


    }
}