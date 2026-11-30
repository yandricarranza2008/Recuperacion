package Bibliotecas;

public class Texto {
    
    public static String mayusculas(String texto) {
        return texto.toUpperCase();
    }

    public static String minusculas(String texto) {
        return texto.toLowerCase();
    }

    public static int contarCaracteres(String texto) {
        return texto.length();
    }

    public static String invertir(String texto) {
        return new StringBuilder(texto).reverse().toString();
    }
}

