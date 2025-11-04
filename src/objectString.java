public class objectString {
    public static void main(String[] args) {
        // === Manejo de Object String en java ===

        // String literal (usa el String Pool)
        String x1 = "Hola";
        String x2 = "Hola";
        String x3 = "Hola";
        System.out.println("s1 == s3 - " + x1.equals(x3)); // false > diferente referencia
        System.out.println("s1.equals(s3) - " + x1.equals(x3)); // true > contenido igual

        // Inmutabilidad de String
        String texto = "Java";
        texto.concat(" es genial"); // no significa el original
        System.out.println("\nTexto original (Inmutable): " + texto); // sigue siendo "Java"
        texto = texto.concat(" es genial"); // reasignación de valor en memoria
        texto += " es genial +++"; // reasignación de valor en memoria
        texto += " en web";
        texto += " y en aplicación";
        texto += " de escritorio";
        texto = texto.replace("+++", " fff");
        System.out.println("Texto reasignado: " + texto);

        // Problema de concateniación en bucles
        String concatMal = "";
        for (int i = 0; i < 5; i++) {
            concatMal += 1 + ""; // crea un nuevo objeto String en cada iteración
        }

        System.out.println("\nConcatenación ineficiente: " + concatMal);

        // Uso correcto con StringBuilder (mutable)
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            sb.append(i).append(" ").append(" hola").append("como estas?")
                    .append("c")
                    .append("v");
        }
        System.out.println("Concatenacion efeciente con StringBuilder: " + sb.toString());


        // Comparacion de rendimiento (ejemplo basico)
        long inicio1 = System.nanoTime();
        String test1 = "";
        for (int i = 0; i < 1000; i++) {
            test1 += 1 + ""; // mala practica
        }
        long fin1 = System.nanoTime();

        long inicio2 = System.nanoTime();
        StringBuilder test2 = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            test2.append(i);
        }
        long fin2 = System.nanoTime();

        System.out.println("\nTiempo concatenacion con String (ns):" + (fin1 - inicio1));
        System.out.println("Tiene concatenacion con StringBuilder (ns):" + (fin2 - inicio2));

        // StringBuffer (Similar a stringBuilder pero sincronizado - seguro en hilos)
        StringBuffer sbf = new StringBuffer("Thread -Safe");
        sbf.append("pero mas lento");
        System.out.println("\nUso de stringBuffer: " + sbf);

        // === Ejercicio String Pool y Heap ===

        // Declaracion de Strings
        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");
        String s4 = new String("Java");
        String s5 = new String("Java").intern();

        // Comparación con ==
        System.out.println("s1 == s2 -> " + s1 == s2); // Pool
        System.out.println("s1 == s3 -> " + s1 == s3); // Heap vs Pool
        System.out.println("s1 == s4 -> " + s1 == s4); // Heap distintos
        System.out.println("s1 == s5 -> " + s1 == s5); // Pool despues de intern()

        // Comparacion con equals
        System.out.println("\ns1.equals(s2) -> " + s1.equals(s2));
        System.out.println("s1.equals(s3) -> " + s1.equals(s3));
        System.out.println("s1.equals(s4) -> " + s1.equals(s4));
        System.out.println("s1.equals(s5) -> " + s1.equals(s5));

        // Reasignacion y concatenacion
        s3 = s3 + "Programing"; // crea un nuevo objeto
        System.out.println("\nDespues de concatenear s3: " + s3);
        System.out.println("s3 == s4 -> " + (s3 == s4)); // Ahora son distintos

        // 4. Internación después de concatenacion
        String s6 = s3.intern();
        System.out.println("s6 (inter de s3) -> " + s6);
        System.out.println("s6 ==  s1 -> " + (s6 == s1)); // false porque el contenido es diferente

    }
}
