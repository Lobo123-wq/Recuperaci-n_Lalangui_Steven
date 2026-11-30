# Parte 1. Investigación

## 1. ¿Qué es un paquete (`package`) en Java y por qué los programadores agrupan sus clases en paquetes? Menciona tres razones.

Un paquete en Java es un espacio de nombres que permite organizar clases e interfaces relacionadas. Los programadores agrupan sus clases en paquetes para mantener el proyecto ordenado y facilitar su mantenimiento. También ayuda a evitar conflictos entre clases que tienen el mismo nombre, porque pueden pertenecer a paquetes distintos. Además, los paquetes permiten organizar el acceso a las clases y reutilizar código de manera más clara.

**Fuente:** https://docs.oracle.com/javase/tutorial/java/package/

## 2. ¿Cuál es la diferencia entre una biblioteca estándar (API de Java) y un paquete propio? Da un ejemplo de cada uno tomado del código.

La biblioteca estándar de Java está formada por clases y herramientas que ya vienen con el lenguaje y que podemos utilizar sin programarlas desde cero. En este proyecto se usan clases estándar como `Math`, `Arrays` y `LocalDate`. En cambio, un paquete propio es creado por el programador para organizar sus propias clases. En este trabajo, `bibliotecas` es el paquete propio que contiene las clases `Matematicas`, `Texto`, `Estadistica` y `Fechas`.

**Fuente:** https://docs.oracle.com/javase/tutorial/java/package/

## 3. ¿Por qué `Math` y `String` no necesitan `import`, pero `Arrays`, `Random` y `LocalDate` sí lo necesitan?

`Math` y `String` pertenecen al paquete `java.lang`, que Java importa automáticamente en todos los programas. Por esa razón se pueden utilizar directamente sin escribir `import`. En cambio, `Arrays` y `Random` pertenecen al paquete `java.util`, mientras que `LocalDate` pertenece a `java.time`. Para utilizar estas clases por su nombre simple, se debe importar el paquete correspondiente al inicio del archivo.

**Fuente:** https://docs.oracle.com/javase/tutorial/java/package/usepkgs.html

## 4. ¿Qué significa que un método sea `public static`? ¿Por qué podemos escribir `Matematicas.sumar(2, 3)` sin crear nada antes?

La palabra `public` indica que el método puede ser llamado desde otras clases que tengan acceso a él. La palabra `static` significa que el método pertenece a la clase y no a un objeto específico. Por eso se puede llamar escribiendo el nombre de la clase, un punto y el nombre del método, sin crear un objeto con `new`. Por ejemplo, `Matematicas.sumar(2, 3)` sería una llamada directa a un método estático de la clase `Matematicas`, siempre que ese método exista.

**Fuente:** https://docs.oracle.com/javase/tutorial/java/javaOO/classvars.html
