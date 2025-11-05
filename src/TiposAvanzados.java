import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;

/**
 * Clase principal el proyecto que muestra el uso de Tipo de Datos Avanzados en Java
 * @version 1.0
 * @author Juan
 */

public class TiposAvanzados {
    /**
     *  Metodo principal de la aplicación
     * @param args - Argumentos de linea de comandos (no se usa en esta aplicación)
     */

    public static void main(String[] args) {

        // === Ejemplo BigDecimal, BigInteger, LocalDate y LocalDateTime ===

        // ------ BIGDECIMAL ------
        System.out.println("BigDecimal (finanzas):");
        BigDecimal precio = new BigDecimal("2500.75");
        BigDecimal iva = new BigDecimal("0.16");
        BigDecimal descuento = new BigDecimal("0.10");

        // Calcular IVA y descuento
        BigDecimal conIva = precio.add(precio.multiply(iva));
        BigDecimal conDescuento = descuento.add(descuento.multiply(iva));

        System.out.println("Precio base: " + precio);
        System.out.println("Con IVA (16%): " + conIva);
        System.out.println("Con IVA (10%): " + conDescuento);

        // Interés compuesto: montoFinal = monto * (1 * tasa)^años
        BigDecimal monto = new BigDecimal("10000");
        BigDecimal tasa  = new BigDecimal("0.05");
        int anios = 10;
        BigDecimal montoFinal = monto.multiply((BigDecimal.ONE.add(tasa)).pow(anios));

        System.out.println("Interés compuesto (10 años, 5%): " + montoFinal + "\n");

        // ------ BIGINTEGER ------
        System.out.println("BigInteger (números enormes):");
        int n = 30; // Factorial da 30
        BigInteger factorial = BigInteger.ONE;
        for (int i = 1; i <= n; i++) {
            factorial = factorial.multiply(BigInteger.valueOf(i));
        }

        System.out.println("Factorial de  " + n + ": " + factorial + "\n");

        // ------ LOCALDATE ------
        System.out.println("LocalDate (fechas):");
        LocalDate hoy =  LocalDate.now();
        LocalDate navidad = LocalDate.of(2025, 12, 25);

        Period periodo = Period.between(navidad, hoy);
        System.out.println("Hoy: " + hoy);
        System.out.println("Navidad: " + navidad);
        System.out.println("Faltan: " + periodo.getMonths() + "meses y " + periodo.getDays() + "dias\n");

        // ------ LOCALDATATIME ------
        System.out.println("LocalDateTime (fecha y hora):");
        LocalDateTime ahora = LocalDateTime.now();
        LocalDateTime evento = LocalDateTime.of(2025, 10, 10, 15, 30); //yyyy-mm-dd hh:30

        DateTimeFormatter formato =  DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        System.out.println("Ahora: " + ahora.format(formato));
        System.out.println("Evento: " + evento.format(formato));

        Duration duracion = Duration.between(evento, ahora);
        System.out.println("Faltan " + duracion.toHours() + " horas (" + duracion.toDays() + " dias)");


    }
}
