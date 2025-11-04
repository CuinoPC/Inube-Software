public class DatosTipoWrapper {
    /**
     * Método principal de la aplicacion
     *
     * @param args Argumentos de línea de comandos (no se usa en esta aplicacion)
     **/
    public static void main(String[] args) {

        // === Tipos de Datos Wrappers en Java ===

        // Byte
        Byte edad = 25;
        System.out.println("\nByte edad: " + edad);
        System.out.println("Byte MAX_VALUE = " + Byte.MAX_VALUE);
        System.out.println("Byte MIN_VALUE = " + Byte.MIN_VALUE);

        // Short
        Short anio = 2025;
        System.out.println("\nShort anio: " + anio);
        System.out.println("Short MIN_VALUE = " + Short.MIN_VALUE);

        // Integer
        Integer poblacionCiudad = 1_500_000;
        System.out.println("\nInteger poblacion Ciudad: " + poblacionCiudad);
        System.out.println("Integer parseInt(\"123\") = " + Integer.parseInt("123")); // String - int
        System.out.println("Integer toHexString(255) = " + Integer.toHexString(255)); // Decimal - Hex

        // Long
        Long poblacionMundial = 8_000_000_000L;
        System.out.println("\nLong poblacionMundial: " + poblacionMundial);
        System.out.println("Long compare(100L, 200L) = " + Long.compare(100L, 200L));

        // Float
        Float precio = 99.99f;
        System.out.println("\n Float precio: " + precio);
        System.out.print("Float isNaN(0.0f / 0.0f) = " + Float.isNaN(0.0f / 0.0f));

        // Double
        Double pi = 3.141592653589793;;
        System.out.println("\n Double pi: " + pi);
        System.out.println("Double value0f(\"2.718\") = " + Double.valueOf("2.718"));

        // Character
        Character inicial = 'C';
        System.out.println("\nCharacter inicial: " + inicial);
        System.out.println("Character.isLetter('9') = " + Character.isLetter('9'));
        System.out.println("Character.toLowerCase('A' = )" +  Character.toLowerCase('A'));

        // Boolean
        Boolean esJavaGenial =  Boolean.TRUE;
        System.out.println("\nBoolean es Java Genial = " + esJavaGenial);
        System.out.println("Boolean.parseBoolean(\"false\") = " + Boolean.parseBoolean("false"));

        // === Operaciones con Wrappers ===
        System.out.println("\n=== Operaciones con wrappers ===");

        Integer x = 10;
        Integer y = 20;

        // Autoboxing y unboxing
        int suma = x + y; // detras de camara se desampaqueta
        System.out.println("suma (x + y) = " + suma);

        // comparaciones
        System.out.println("x.compareTo(y) = " + x.compareTo(y));
        System.out.println("x.equals(y) = " + x.equals(y));

        //Conversiones de tipos
        String str = x.toString();
        System.out.println("x.toString() = " + str);

        int numero = Integer.parseInt("1234");
        System.out.println("Interger.parseInt(\"12345\") = " + numero);
    }
}
