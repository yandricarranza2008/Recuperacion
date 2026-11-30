import Bibliotecas.Estadistica;
import Bibliotecas.Fechas;
import Bibliotecas.Matematicas;
import Bibliotecas.Texto;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n=========================================");
            System.out.println("     MENÚ PRINCIPAL DE BIBLIOTECAS");
            System.out.println("=========================================");
            System.out.println("1. Biblioteca Matemáticas");
            System.out.println("2. Biblioteca Texto");
            System.out.println("3. Biblioteca Estadística");
            System.out.println("4. Biblioteca Fechas");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");

            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
                sc.nextLine(); // Limpiar buffer
            } else {
                System.out.println("Error: Ingresa un número válido del 1 al 5.");
                sc.nextLine();
                continue;
            }

            switch (opcion) {
                case 1:
                    menuMatematicas(sc);
                    break;
                case 2:
                    menuTexto(sc);
                    break;
                case 3:
                    menuEstadistica(sc);
                    break;
                case 4:
                    menuFechas(sc);
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Elige del 1 al 5.");
            }
        } while (opcion != 5);

        sc.close();
    }

    public static void menuMatematicas(Scanner sc) {
        System.out.println("\n--- BIBLIOTECA MATEMÁTICAS ---");
        System.out.print("Ingresa el primer número (a): ");
        double a = sc.nextDouble();
        System.out.print("Ingresa el segundo número (b): ");
        double b = sc.nextDouble();
        sc.nextLine();

        System.out.println("Suma: " + Matematicas.sumar(a, b));
        System.out.println("Resta: " + Matematicas.restar(a, b));
        System.out.println("Multiplicación: " + Matematicas.multiplicar(a, b));
        
        if (b == 0) {
            System.out.println("División: No se puede dividir para 0 (devuelve " + Matematicas.dividir(a, b) + ")");
        } else {
            System.out.println("División: " + Matematicas.dividir(a, b));
        }

        System.out.println("Potencia (a ^ b): " + Matematicas.potencia(a, b));

        if (a >= 0) {
            System.out.println("Raíz cuadrada de " + a + ": " + Matematicas.raiz(a));
        } else {
            System.out.println("Raíz cuadrada: No se puede calcular raíz de un número negativo.");
        }
    }

    public static void menuTexto(Scanner sc) {
        System.out.println("\n--- BIBLIOTECA TEXTO ---");
        String frase = "";
        while (frase.trim().isEmpty()) {
            System.out.print("Ingresa un texto o frase: ");
            frase = sc.nextLine();
        }

        System.out.println("En mayúsculas: " + Texto.mayusculas(frase));
        System.out.println("En minúsculas: " + Texto.minusculas(frase));
        System.out.println("Cantidad de caracteres: " + Texto.contarCaracteres(frase));
        System.out.println("Texto invertido: " + Texto.invertir(frase));
    }

    public static void menuEstadistica(Scanner sc) {
        System.out.println("\n--- BIBLIOTECA ESTADÍSTICA ---");
        int cantidad = 0;
        while (cantidad <= 0) {
            System.out.print("¿Cuántas notas aleatorias deseas generar? (mínimo 1): ");
            cantidad = sc.nextInt();
            if (cantidad <= 0) {
                System.out.println("Error: La cantidad debe ser mayor a 0.");
            }
        }
        sc.nextLine();

        int[] notas = Estadistica.generarNotas(cantidad);
        System.out.println("Notas generadas: " + Arrays.toString(notas));
        System.out.println("Notas ordenadas: " + Arrays.toString(Estadistica.ordenar(notas)));
        System.out.printf("Promedio: %.2f\n", Estadistica.promedio(notas));
        System.out.println("Nota máxima: " + Estadistica.maximo(notas));
        System.out.println("Nota mínima: " + Estadistica.minimo(notas));
        System.out.println("Total aprobados (>= 14): " + Estadistica.aprobados(notas));
    }

    public static void menuFechas(Scanner sc) {
        System.out.println("\n--- BIBLIOTECA FECHAS ---");
        int anio = 0, mes = 0, dia = 0;

        while (anio < 1920 || anio > LocalDate.now().getYear()) {
            System.out.print("Ingresa tu año de nacimiento (ej. 2005): ");
            anio = sc.nextInt();
        }
        while (mes < 1 || mes > 12) {
            System.out.print("Ingresa tu mes de nacimiento (1 - 12): ");
            mes = sc.nextInt();
        }
        while (dia < 1 || dia > 31) {
            System.out.print("Ingresa tu día de nacimiento (1 - 31): ");
            dia = sc.nextInt();
        }

        LocalDate nacimiento;
        try {
            nacimiento = LocalDate.of(anio, mes, dia);
        } catch (Exception e) {
            System.out.println("Fecha inválida, se usará 01/01/2000 por defecto.");
            nacimiento = LocalDate.of(2000, 1, 1);
        }

        System.out.println("Fecha formateada: " + Fechas.formatear(nacimiento));
        System.out.println("Día de la semana: " + Fechas.diaSemana(nacimiento));
        System.out.println("Edad actual: " + Fechas.calcularEdad(nacimiento) + " años");
        System.out.println("Días vividos: " + Fechas.diasVividos(nacimiento) + " días");

        int diasSumar = -1;
        while (diasSumar < 0) {
            System.out.print("¿Cuántos días deseas sumar a la fecha de hoy?: ");
            diasSumar = sc.nextInt();
        }
        sc.nextLine();

        LocalDate nuevaFecha = Fechas.sumarDias(LocalDate.now(), diasSumar);
        System.out.println("Fecha resultante: " + Fechas.formatear(nuevaFecha));
    }
}