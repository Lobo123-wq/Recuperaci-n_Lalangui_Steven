package bibliotecas;


/**
 * Biblioteca propia de operaciones matemáticas.
 * Todos los métodos son public static, como solicita la tarea.
 */
public class Matematicas {

    // Devuelve el valor absoluto utilizando Math.abs de Java.
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html
    public static double valorAbsoluto(double n) {
        return Math.abs(n);
    }

    // Devuelve el mayor de dos números utilizando Math.max.
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html
    public static double mayor(double a, double b) {
        return Math.max(a, b);
    }

    // Redondea un número al entero más cercano utilizando Math.round.
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html
    public static long redondear(double n) {
        return Math.round(n);
    }

    // Comprueba si un entero es par usando el residuo de la división.
    public static boolean esPar(int n) {
        return n % 2 == 0;
    }

    // Calcula el factorial de un entero no negativo.
    // Se limita a 20 para evitar desbordamiento del tipo long.
    public static long factorial(int n) {
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("El factorial admite valores de 0 a 20.");
        }
        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }

    // Determina si un número entero mayor que 1 es primo.
    public static boolean esPrimo(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Calcula una potencia entera no negativa mediante multiplicaciones.
    public static long potencia(int base, int exponente) {
        if (exponente < 0 || exponente > 30) {
            throw new IllegalArgumentException("El exponente debe estar entre 0 y 30.");
        }
        long resultado = 1;
        for (int i = 0; i < exponente; i++) {
            resultado *= base;
        }
        return resultado;
    }

    // Comprueba si un entero positivo es un número perfecto.
    // Un número perfecto es igual a la suma de sus divisores propios.
    public static boolean esPerfecto(int n) {
        if (n <= 1) return false;
        int suma = 1;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                suma += i;
                if (i != n / i) suma += n / i;
            }
        }
        return suma == n;
    }

    /* Métodos de demostración y lectura trasladados a App.java:
       la biblioteca contiene operaciones reutilizables, no el menú. */
}
