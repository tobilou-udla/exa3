import java.util.Scanner;
 
/**
 * Taller Programación III
 * Detección de palíndromos y capicúas
 * usando obligatoriamente Stack y Queue.
 *
 * Autor: Jaime Hidalgo
 */
public class Main {
 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 
        System.out.print("Ingrese una cadena: ");
        String entrada = scanner.nextLine();
 
        // Preprocesar: eliminar espacios y convertir a minúsculas
        String procesada = Preprocesador.limpiar(entrada);
 
        // Detectar si es número o texto
        if (Preprocesador.esNumero(procesada)) {
            VerificadorCapicua verificador = new VerificadorCapicua(procesada);
            boolean esCapicua = verificador.verificar();
            System.out.println(esCapicua ? "Es capicúa" : "No es palíndromo ni capicúa");
        } else {
            VerificadorPalindromo verificador = new VerificadorPalindromo(procesada);
            boolean esPalindromo = verificador.verificar();
            System.out.println(esPalindromo ? "Es palíndromo" : "No es palíndromo ni capicúa");
        }
 
        scanner.close();
    }
}
 
/*
 * ============================================================
 *  ANÁLISIS DE COMPLEJIDAD (Big-O)
 * ============================================================
 *
 * Sea n = número de caracteres de la cadena procesada.
 *
 * 1. Preprocesamiento (limpiar):
 *    - replaceAll + toLowerCase → O(n)
 *
 * 2. Inserción en Stack y Queue:
 *    - Se recorre la cadena una vez e inserta en ambas estructuras.
 *    - Cada push/offer es O(1) amortizado en ArrayDeque.
 *    - Total: O(n)
 *
 * 3. Comparación (poll/pop por cada carácter):
 *    - Se realiza n extracciones, cada una O(1).
 *    - Total: O(n)
 * ──────────────────────────────────────────────
 *  Complejidad TEMPORAL total:  O(n)
 *  Complejidad ESPACIAL total:  O(n)
 * ──────────────────────────────────────────────
 *
 * No hay bucles anidados ni llamadas recursivas,
 * por lo que el algoritmo es lineal respecto al
 * tamaño de la entrada.
 * ============================================================
 */