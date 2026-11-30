import java.time.LocalDate;
import java.util.Scanner;

import bibliotecas.Matematicas;
import bibliotecas.Texto;
import bibliotecas.Estadistica;
import bibliotecas.Fechas;

/**
 * Clase principal del proyecto. Desde aquí se realizan TODAS las llamadas
 * de prueba a los métodos de las cuatro bibliotecas y se muestran sus salidas.
 */
public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n============================================");
            System.out.println("       SISTEMA DE BIBLIOTECAS PROPIAS");
            System.out.println("============================================");
            System.out.println("1. Probar biblioteca Matemáticas");
            System.out.println("2. Probar biblioteca Texto");
            System.out.println("3. Probar biblioteca Estadística");
            System.out.println("4. Probar biblioteca Fechas");
            System.out.println("5. Probar TODAS las bibliotecas");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = leerEntero(sc);

            switch (opcion) {
                case 1:
                    probarMatematicas();
                    break;
                case 2:
                    probarTexto();
                    break;
                case 3:
                    probarEstadistica();
                    break;
                case 4:
                    probarFechas();
                    break;
                case 5:
                    // Esta opción ejecuta desde App todos los métodos de las cuatro bibliotecas.
                    probarMatematicas();
                    probarTexto();
                    probarEstadistica();
                    probarFechas();
                    break;
                case 6:
                    System.out.println("Programa finalizado. ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción incorrecta. Seleccione del 1 al 6.");
            }
        } while (opcion != 6);

        sc.close();
    }

    // Llama y muestra los resultados de todos los métodos de Matematicas.
    private static void probarMatematicas() {
        System.out.println("\n========== BIBLIOTECA MATEMATICAS ==========");
        double numero = -8.6;
        double otro = 12.4;
        int entero = 6;
        System.out.println("valorAbsoluto(" + numero + ") = " + Matematicas.valorAbsoluto(numero));
        System.out.println("mayor(" + numero + ", " + otro + ") = " + Matematicas.mayor(numero, otro));
        System.out.println("redondear(" + numero + ") = " + Matematicas.redondear(numero));
        System.out.println("esPar(" + entero + ") = " + Matematicas.esPar(entero));
        System.out.println("factorial(5) = " + Matematicas.factorial(5));
        System.out.println("esPrimo(17) = " + Matematicas.esPrimo(17));
        System.out.println("potencia(2, 5) = " + Matematicas.potencia(2, 5));
        System.out.println("esPerfecto(28) = " + Matematicas.esPerfecto(28));
    }

    // Llama y muestra los resultados de todos los métodos de Texto.
    private static void probarTexto() {
        System.out.println("\n=============== BIBLIOTECA TEXTO ===============");
        String frase = "Anita lava la tina";
        System.out.println("Texto de prueba: " + frase);
        System.out.println("contarVocales = " + Texto.contarVocales(frase));
        System.out.println("esPalindromo = " + Texto.esPalindromo(frase));
        System.out.println("contarPalabras = " + Texto.contarPalabras(frase));
        System.out.println("reemplazar = " + Texto.reemplazar(frase, "tina", "ropa"));
        System.out.println("primeraMayuscula = " + Texto.primeraMayuscula("java es útil"));
        System.out.println("invertirTexto = " + Texto.invertirTexto("Java"));
        System.out.println("quitarEspacios = " + Texto.quitarEspacios("Hola mundo Java"));
    }

    // Llama y muestra los resultados de todos los métodos de Estadistica.
    private static void probarEstadistica() {
        System.out.println("\n============ BIBLIOTECA ESTADISTICA ============");
        int[] notas = {8, 5, 9, 6, 10, 8};
        System.out.print("Notas: ");
        for (int nota : notas) System.out.print(nota + " ");
        System.out.println();
        System.out.println("reprobados = " + Estadistica.reprobados(notas));
        System.out.println("rango = " + Estadistica.rango(notas));
        System.out.println("mediana = " + Estadistica.mediana(notas));
        System.out.println("existeNota(9) = " + Estadistica.existeNota(notas, 9));
        System.out.println("promedio = " + Estadistica.promedio(notas));
        System.out.println("notaMayor = " + Estadistica.notaMayor(notas));
        // También se ejecuta la validación pública del arreglo.
        Estadistica.validarNotas(notas);
        System.out.println("validarNotas = arreglo válido");
    }

    // Llama y muestra los resultados de todos los métodos de Fechas.
    private static void probarFechas() {
        System.out.println("\n=============== BIBLIOTECA FECHAS ===============");
        int anio = 2024;
        LocalDate fecha = LocalDate.of(2026, 11, 30);
        LocalDate otra = LocalDate.of(2027, 1, 15);
        System.out.println("esBisiesto(" + anio + ") = " + Fechas.esBisiesto(anio));
        System.out.println("sumarMeses(" + fecha + ", 2) = " + Fechas.sumarMeses(fecha, 2));
        System.out.println("diasHasta(" + fecha + ", " + otra + ") = " + Fechas.diasHasta(fecha, otra));
        System.out.println("nombreMes(" + fecha + ") = " + Fechas.nombreMes(fecha));
        System.out.println("sumarDias(" + fecha + ", 10) = " + Fechas.sumarDias(fecha, 10));
        System.out.println("aniosEntre(2000-01-01, 2026-11-30) = "
                + Fechas.aniosEntre(LocalDate.of(2000, 1, 1), fecha));
    }

    // Lee una opción entera y evita que una entrada de texto detenga el menú.
    private static int leerEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Entrada inválida. Ingrese un número: ");
            sc.next();
        }
        return sc.nextInt();
    }
}
