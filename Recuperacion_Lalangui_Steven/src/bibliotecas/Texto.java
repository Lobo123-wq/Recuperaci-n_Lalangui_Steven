package bibliotecas;


/**
 * Biblioteca propia para operaciones con cadenas de texto.
 */
public class Texto {

    // Cuenta las vocales de una cadena. Convierte a minúsculas para simplificar.
    public static int contarVocales(String texto) {
        int contador = 0;
        String cadena = texto.toLowerCase();
        for (int i = 0; i < cadena.length(); i++) {
            if ("aeiouáéíóú".indexOf(cadena.charAt(i)) >= 0) {
                contador++;
            }
        }
        return contador;
    }

    // Comprueba si un texto es palíndromo, ignorando espacios y mayúsculas.
    // Utiliza replace y StringBuilder.reverse.
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html
    public static boolean esPalindromo(String texto) {
        String limpio = texto.toLowerCase().replaceAll("[^\\p{L}\\p{N}]", "");
        String invertido = new StringBuilder(limpio).reverse().toString();
        return limpio.equals(invertido);
    }

    // Cuenta las palabras separadas por uno o varios espacios.
    // Utiliza trim y split de String.
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html
    public static int contarPalabras(String texto) {
        String limpio = texto.trim();
        if (limpio.isEmpty()) {
            return 0;
        }
        return limpio.split("\\s+").length;
    }

    // Reemplaza todas las apariciones de una palabra o fragmento.
    // Utiliza replace de String.
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html
    public static String reemplazar(String texto, String buscar, String nuevo) {
        return texto.replace(buscar, nuevo);
    }

    // Convierte la primera letra a mayúscula y conserva el resto del texto.
    public static String primeraMayuscula(String texto) {
        String limpio = texto.trim();
        if (limpio.isEmpty()) {
            return limpio;
        }
        return limpio.substring(0, 1).toUpperCase() + limpio.substring(1);
    }

    // Devuelve el texto invertido utilizando StringBuilder.
    public static String invertirTexto(String texto) {
        return new StringBuilder(texto).reverse().toString();
    }

    // Elimina todos los espacios en blanco de una cadena.
    public static String quitarEspacios(String texto) {
        return texto.replaceAll("\\s+", "");
    }

    /* La lectura de datos y las llamadas de demostración se realizan
       desde App.java para mantener esta biblioteca independiente. */
}
