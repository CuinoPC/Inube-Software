/**
 * Clase principal del proyecto
 *
 * @author JuanAnguiano
 * version 1.0
 */

public class Main {
    public static void main(String[] args) {

        /*
         * Método principal de aplicación
         * @param args argumento de línea de comando (no se usa en esta aplicación
         */

        // El byte es un entero pequeño que va del -128 al 127, ocupa un byte "8 bits"
        byte edad = 25;
        System.out.println("byte edad = " + edad);

        // short: Entero mediano (-32,768 a 32,767), ocupa 2 bytes
        short anio = 1900;
        System.out.println("short año = " + anio);

        // int: Entero estándar (-2,147,483,648 a 2,147,483,647), ocupa 4 bytes
        int poblacionCiudad = 1500000;
        System.out.println("int de poblacion ciudad = " + poblacionCiudad);

        // long: Entero muy grande, ocupa 8 bytes
        long poblacionMundial = 8_000_000_000L; // nota la "L" al final
        System.out.println("long población mundial = " + poblacionMundial);

        // float: Número decimal de 32 bits (menos preciso que double)
        float precio = 99.99f;
        System.out.println("float precio = " + precio);

        // double: Número decimal de 64 bits (más preciso)
        double pi = 3.141592653589793;
        System.out.println("double pi = " + pi);

        // char: Carácter único en Unicode (16 bits)
        char inicial = 'C';
        System.out.println("char inicial = " + inicial);

        // boolean: Valor logico true/false
        boolean esJavaGenial = true;
        System.out.println("boolean es Java genial = " + esJavaGenial);

        // === Operaciones Básicas ===
        int suma = edad + anio; // byte y short se convierten en int en operaciones
        System.out.println("\nOperacion suma: edad + año " + suma);

        int resta = anio - edad;
        System.out.println("\nOperacion Resta: año - edad = " + resta);

        double division = pi / 2;
        System.out.println("\nOperacion Division: pi / 2 = " + division);

        double multiplicacion = pi * 2;
        System.out.println("\nOperacion Multiplicacion: pi * 2 = " + multiplicacion);

        boolean comparacion =  poblacionCiudad > 1_000_000;
        System.out.println("\n¿La población de la ciudad es mayor a 1,000,000? " + comparacion);

        // Convertir de un tipo a otro (casting)
        int precioEntero = (int) precio; // se trunce la parte decimal de 99.99f se convierte a 99
        System.out.println("\nCasting float > int, precioEntero = " + precioEntero);

    }
}

