package bibliotecas;

import java.time.LocalDate;
import java.time.Year;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Biblioteca propia para trabajar con fechas usando java.time.
 */
public class Fechas {

    // Comprueba si el año es bisiesto mediante Year.isLeap.
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/Year.html
    public static boolean esBisiesto(int anio) {
        return Year.isLeap(anio);
    }

    // Suma una cantidad de meses a una fecha mediante LocalDate.plusMonths.
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/LocalDate.html
    public static LocalDate sumarMeses(LocalDate fecha, int meses) {
        return fecha.plusMonths(meses);
    }

    // Calcula los días entre dos fechas mediante ChronoUnit.DAYS.between.
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/temporal/ChronoUnit.html
    public static long diasHasta(LocalDate inicio, LocalDate fin) {
        return ChronoUnit.DAYS.between(inicio, fin);
    }

    // Devuelve el nombre del mes en español usando DateTimeFormatter y Locale.
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/LocalDate.html
    public static String nombreMes(LocalDate fecha) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("MMMM", Locale.forLanguageTag("es-ES"));
        String nombre = fecha.format(formato);
        return nombre.substring(0, 1).toUpperCase(Locale.forLanguageTag("es-ES")) + nombre.substring(1);
    }

    // Suma días a una fecha y devuelve la nueva fecha.
    public static LocalDate sumarDias(LocalDate fecha, long dias) {
        return fecha.plusDays(dias);
    }

    // Calcula los años completos transcurridos entre dos fechas.
    public static long aniosEntre(LocalDate inicio, LocalDate fin) {
        return ChronoUnit.YEARS.between(inicio, fin);
    }

    /* La lectura de fechas y las llamadas de demostración se realizan
       desde App.java para mantener esta biblioteca independiente. */
}
