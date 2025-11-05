import java.util.List;

public class Bucles {

    public static void main(String[] args) {

        // === Ejemplos de Bucles ===

        // while
        int contador = 1;

        while (contador <= 5) {
            System.out.println("Contador: " + contador);
            contador++;
        }

        // Do while
        int numero = 1;
        do {
             System.out.println("Numero: " + numero);
             numero++;
        } while (numero <= 5);

        // For clasico
        for  (int i = 1; i <= 5; i++) {
            System.out.println("Iteracion: " + i);
        }

        // for-each (enhanced for)
        String[] frutas = {"Manzana", "Banan", "Naranja", "Cereza"};

        for (String fruta : frutas) {
            System.out.println("Fruta: " + fruta);
        }

        List<String> nombres = List.of("Ana", "Pedro", "Luis", "Mario");

        // for each para listas
        nombres.forEach(System.out::println);

        // for-each para listas
        nombres.forEach(n -> System.out.println(n.toLowerCase()));

        // Steam (desde java 8)
        // Steam forEach con lambda
        nombres.stream()
                .forEach(nombre -> System.out.println("Nombre: " + nombre));

        // Stream Filtrar y recorrer
        System.out.println("\nNombres con más de 3 letras");
        nombres.stream()
                .filter(n -> n.length() == 3)
                .forEach(System.out::println);

        // Usa for-each cuando solo necesitan recorrer la colección sin indices.
        // Usa while o do-while si no sabes cuántas iteraciones habrá (ejemplo: leer hasta que el usuario escriba "Salir")
        // Evita bucles infinitos asegurandoses de actualizarla condición dentro del ciclo.
        // Prefieres Streams cuando necesites operaciones de filtrado, mapeo o transformaciones en colecciones.
        // No mezclas demasiado lógica dentro del bucle - extrae a métodos si es necesario.
    }
}