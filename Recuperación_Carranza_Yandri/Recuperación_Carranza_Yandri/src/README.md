# Tarea de Recuperación: Ampliación de Bibliotecas en Java

**Asignatura:** Fundamentos de Programación (NRC 37712)  
**Docente:** Ing. Esteban Gonzabay Jimenez Mgtr.  

---

## Parte 1. Investigación

**1. ¿Qué es un paquete (package) en Java y por qué los programadores agrupan sus clases en paquetes? Menciona tres razones.**  

Un paquete en Java es una carpeta o espacio de nombres que sirve para organizar clases relacionadas dentro de un proyecto. Los programadores los utilizan principalmente por tres razones: primero, para mantener el código ordenado y fácil de encontrar según su función; segundo, para evitar conflictos de nombres cuando existen dos clases llamadas igual en distintas partes del sistema; y tercero, para controlar el acceso y permitir reutilizar módulos de código en otros programas de manera sencilla.  
*Fuente:* https://docs.oracle.com/javase/tutorial/java/package/packages.html

**2. ¿Cuál es la diferencia entre una biblioteca estándar (API de Java) y un paquete propio? Da un ejemplo de cada uno tomado del código base.**  

La biblioteca estándar (API de Java) es un conjunto de clases y métodos que ya vienen instalados con el lenguaje listos para usarse en cualquier programa, mientras que un paquete propio es una carpeta creada por el mismo programador para guardar sus propias herramientas y funciones. Un ejemplo de biblioteca estándar en el código base es `java.util.Arrays` (o `java.time.LocalDate`), y un ejemplo de paquete propio es `package bibliotecas;` donde guardamos nuestras clases como `Matematicas` o `Texto`.  
*Fuente:* https://www.w3schools.com/java/java_packages.asp

**3. ¿Por qué Math y String no necesitan import, pero Arrays, Random y LocalDate sí lo necesitan?**  

Las clases `Math` y `String` no necesitan ser importadas porque pertenecen al paquete fundamental `java.lang`, el cual el compilador de Java carga de forma automática en todos los programas por ser esencial. En cambio, clases como `Arrays`, `Random` y `LocalDate` están ubicadas en otros paquetes más específicos (`java.util` y `java.time`), por lo que debemos escribir `import` para indicarle al compilador exactamente dónde ir a buscarlas.  
*Fuente:* https://dev.java/learn/packages/

**4. ¿Qué significa que un método sea public static? ¿Por qué podemos escribir Matematicas.sumar(2, 3) sin crear nada antes?**  

Que un método sea `public` significa que es accesible desde cualquier otra clase o paquete del proyecto, y que sea `static` indica que el método pertenece directamente a la clase y no a un objeto individual. Gracias a la palabra `static`, no necesitamos instanciar ni crear una variable con `new Matematicas()` en la memoria, sino que podemos llamar a la función directamente usando el nombre de la clase seguido de un punto, como `Matematicas.sumar(2, 3)`.  
*Fuente:* https://moodle.upm.es/en-abierto/pluginfile.php/587/mod_label/intro/19-packages-o-paquetes.pdf

---

## Lista de Métodos Nuevos Implementados

| Biblioteca | Método | Descripción |
| :--- | :--- | :--- |
| **Matematicas** | `valorAbsoluto(double n)` | Devuelve el valor positivo de un número usando `Math.abs`. |
| **Matematicas** | `mayor(double a, double b)` | Compara dos números y retorna el mayor usando `Math.max`. |
| **Matematicas** | `esPar(int n)` | Verifica si un número entero es par mediante el operador módulo (`%`). |
| **Texto** | `contarVocales(String t)` | Recorre una cadena con `charAt` y cuenta cuántas vocales contiene. |
| **Texto** | `reemplazar(String t, String a, String b)` | Sustituye una subcadena por otra dentro de un texto usando `replace`. |
| **Estadistica** | `reprobados(int[] notas)` | Cuenta cuántas calificaciones del arreglo son menores a 14. |
| **Estadistica** | `existeNota(int[] notas, int nota)` | Ordena el arreglo y busca si existe una nota específica usando `Arrays.binarySearch`. |
| **Fechas** | `esBisiesto(int anio)` | Comprueba si un año dado es bisiesto utilizando `LocalDate.isLeapYear`. |
| **Fechas** | `sumarMeses(LocalDate f, int meses)` | Suma una cantidad determinada de meses a una fecha usando `LocalDate.plusMonths`. |

---

## Enlaces Consultados

* Paquetes en Java (Oracle Tutorial): https://docs.oracle.com/javase/tutorial/java/package/packages.html
* Java Packages & API (W3Schools): https://www.w3schools.com/java/java_packages.asp
* Packages en Dev.java (Oracle): https://dev.java/learn/packages/
* Capítulo Packages o Paquetes (UPM): https://moodle.upm.es/en-abierto/pluginfile.php/587/mod_label/intro/19-packages-o-paquetes.pdf
* Documentación Javadoc `Math`: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html
* Documentación Javadoc `String`: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html
* Documentación Javadoc `Arrays`: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html
* Documentación Javadoc `LocalDate`: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/LocalDate.html

---

## Capturas de Ejecución

*(Pega aquí las capturas de pantalla ejecutando cada opción del menú en tu terminal)*