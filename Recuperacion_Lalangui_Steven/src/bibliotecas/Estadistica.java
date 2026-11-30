package bibliotecas;

import java.util.Arrays;

/**
 * Biblioteca propia para cálculos estadísticos sencillos con arreglos.
 */
public class Estadistica {

    // Cuenta cuántas notas son menores que 7.
    public static int reprobados(int[] notas) {
        validarNotas(notas);
        int contador = 0;
        for (int nota : notas) {
            if (nota < 7) {
                contador++;
            }
        }
        return contador;
    }

    // Devuelve el rango: nota mayor menos nota menor.
    // Ordena una copia para no modificar el arreglo original.
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html
    public static int rango(int[] notas) {
        validarNotas(notas);
        int[] copia = Arrays.copyOf(notas, notas.length);
        Arrays.sort(copia);
        return copia[copia.length - 1] - copia[0];
    }

    // Calcula la mediana usando Arrays.sort sobre una copia.
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html
    public static double mediana(int[] notas) {
        validarNotas(notas);
        int[] copia = Arrays.copyOf(notas, notas.length);
        Arrays.sort(copia);
        int mitad = copia.length / 2;
        if (copia.length % 2 == 1) {
            return copia[mitad];
        }
        return (copia[mitad - 1] + copia[mitad]) / 2.0;
    }

    // Busca una nota con Arrays.binarySearch; primero ordena una copia.
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html
    public static boolean existeNota(int[] notas, int nota) {
        validarNotas(notas);
        int[] copia = Arrays.copyOf(notas, notas.length);
        Arrays.sort(copia);
        return Arrays.binarySearch(copia, nota) >= 0;
    }

    // Valida que el arreglo exista y contenga al menos un dato.
    public static void validarNotas(int[] notas) {
        if (notas == null || notas.length == 0) {
            throw new IllegalArgumentException("Debe ingresar al menos una nota.");
        }
    }

    // Calcula el promedio aritmético de las notas.
    public static double promedio(int[] notas) {
        validarNotas(notas);
        long suma = 0;
        for (int nota : notas) suma += nota;
        return (double) suma / notas.length;
    }

    // Devuelve la nota más alta del arreglo.
    public static int notaMayor(int[] notas) {
        validarNotas(notas);
        int mayor = notas[0];
        for (int nota : notas) if (nota > mayor) mayor = nota;
        return mayor;
    }

    /* La captura de datos y las llamadas de demostración se realizan
       desde App.java para mantener esta biblioteca independiente. */
}
