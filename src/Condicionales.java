public class Condicionales {

    public static void main(String[] args) {

        // === Ejemplos de Condicionales ===
        // <>

        // if
        int edad = 20;
        if (edad >= 18) {
            System.out.println("Eres mayor de edad");
        }

        // if - else
        if (edad >= 20) {
            System.out.println("Eres mayor de edad");
        } else {
            System.out.println("Eres menor de edad");
        }

        // Operador ternario
        String mensaje = (edad >= 18) ? "Eres mayor de edad." : "Eres menor de edad.";
        System.out.println(mensaje);

        int numero = -5;
        String tipo = (numero >= 0) ? "Positivo" : "Negativo";
        System.out.println("El número es: " + tipo);

        // if - else if - else
        int nota = 75;
        if (nota >= 90) {
            System.out.println("Excelente");
        } else if (nota >= 70) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }

        // switch
        // Desde Java 14 se pueden usar switch con flechas (->), que son más limpios.
        int dia = 3;
        // Mala implementacion
        if (dia == 1) {
            System.out.println("Lunes");
        }
        if (dia == 2) {
            System.out.println("Martes");
        }
        if (dia == 3) {
            System.out.println("Miercoles");
        }
        if (dia == 4) {
            System.out.println("Jueves");
        }
        if (dia == 5) {
            System.out.println("Viernes");
        } else {
            System.out.println("Fin de Semana");
        }
        // Optimización
        switch (dia) {
            case 1 -> System.out.println("Luenes");
            case 2 -> System.out.println("Martes");
            case 3 -> System.out.println("Miercoles");
            case 4 -> System.out.println("Jueves");
            case 5 -> System.out.println("Viernes");
            default -> System.out.println("Fin de semana");
        }

        // Buenas practicas

        // Condiciones claras y expresivas
        int x = 1;
        int y = 2;
        int z = 3;
        int w = 4;

        // Malo
        if (x == 1 && y != 2 || z == 3 && w < 5) {
            // codigo
        }

        // Mejor
        boolean cumpleCondicion = (x == 1 && y != 2) || (z == 3 && w < 5);
        if (cumpleCondicion) {
            System.out.println("Puedo entrar");
        }

        // Evitar anidaciones profundas
        // Dificil de leer
        boolean tieneIdentificacion = false;
        if (tieneIdentificacion) {
            System.out.println("Puede entrar");
        }

        // Mejor
        if (edad >= 18 && tieneIdentificacion) {
            System.out.println("Puede entrar.");
        }

        // Consideraciones
        // Usar switch en lugar de muchos else if.
        // El operador ternario solo en casos simples
        // Si la lógica es más compleja, es mejor usar if-else para legibilidad

    }

}
