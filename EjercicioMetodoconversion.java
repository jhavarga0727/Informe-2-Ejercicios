public class EjercicioMetodoconversion {

    public static void main(String[] args) {
        // 1. Integer.parseInt(): Convierte una cadena en un entero.
        String num = "123";
        int valorInt = Integer.parseInt(num);
        System.out.println("Integer.parseInt: " + valorInt);
        // 2. Double.parseDouble(): Convierte una cadena en un decimal.

        String precio = "45.6";
        double valorDouble = Double.parseDouble(precio);
        System.out.println("Double.parseDouble: " + valorDouble);

        // 3. Float.parseFloat(): Convierte una cadena en un flotante.
        String nota = "3.5";
        float valorFloat = Float.parseFloat(nota);
        System.out.println("Float.parseFloat: " + valorFloat);

        // 4. Long.parseLong(): Convierte una cadena en un entero largo.
        String grande = "999999";
        long valorLong = Long.parseLong(grande);
        System.out.println("Long.parseLong: " + valorLong);

        // 5. Boolean.parseBoolean(): Convierte una cadena en booleano

        String activo = "true";
        boolean valorBoolean = Boolean.parseBoolean(activo);
        System.out.println("Boolean.parseBoolean: " + valorBoolean);
    }
}
