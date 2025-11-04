public class PrimitivosVsWrappers {
    public static void main(String[] args) {
        // === Tipos de Datos primitivos vs Wrappers en java

        // Declaración básicas
        int primitivoInt = 10;         // tipo primitivo
        Integer wrapperInt = 10;     // tipo wrapper (autoboxing)

        System.out.println("int primitivo = " + primitivoInt);
        System.out.println("integer wrapperInt = " + wrapperInt);

        // Autoboxing y unboxing
        Integer autoBox = primitivoInt; // autoboxing (int - Integer)
        int unBox = wrapperInt; // unboxing (Integer - int)
        System.out.println("\nAutoboxing int - Integer = "  + autoBox);
        System.out.println("Unboxing Integer - int = "  + unBox);

        // Comparaciones
        int a = 100;
        int b = 100;
        Integer x = 100;
        Integer y = 100;
        Integer z = 200;

        System.out.println("\nComparaciones:");
        System.out.println("a == b - " + (a == b)); // true (primitivos comparan valor)
        System.out.println("x == y - " + (x == y)); // true ()

        // Operaciones aritméticas
        int sumaPrimitivos = a + b;
        Integer sumaWrappers = x + y; // unboxing automático al operar
        System.out.println("\nSuma primitivos (a+b) = " + sumaPrimitivos);
        System.out.println("Suma wrappers (x+y) = " + sumaWrappers);

        // Conversación de String a número
        String numeroTexto = "123";
        int numPrimitivos = Integer.parseInt(numeroTexto);
        Integer numWrappers = Integer.valueOf(numeroTexto);
        System.out.println("\nConversión de String: ");
        System.out.println("Integer.parseInt(\"123\") - " + numPrimitivos);
        System.out.println("Integer.valueOf(\"123\") - " + numWrappers);

        // Uso en colecciones (solo wrappers funcionan en colecciones genericas)
        java.util.List<Integer> lista = new java.util.ArrayList<>();
        lista.add(10);
        lista.add(20);
        lista.add(30);

        System.out.println("\nLista con Wrappers:");
        for  (Integer n : lista) {
            System.out.print("Elemento: " + n);
        }

        // Nullability (solo los wrappers pueden ser null)
        Integer puedeSerNull = null;
        System.out.println("\nWrapper con null permitido:");
        System.out.println("Integer puedeSerNull = " + puedeSerNull);

        // Si descomentas esta linea, dará NullPointerException
        // int primitivoNull = puedeSerNull;


    }
}
