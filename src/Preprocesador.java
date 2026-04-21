/**
 * Preprocesador
 * Responsable de limpiar la cadena de entrada y detectar su tipo.
 */
public class Preprocesador {

    /**
     * Elimina espacios en blanco y convierte a minúsculas.
     */
    public static String limpiar(String entrada) {
        // Eliminar todos los espacios y pasar a minúsculas
        return entrada.replaceAll("\\s+", "").toLowerCase();
    }

    /**
     * Determina si la cadena representa un número entero.
     */
    public static boolean esNumero(String cadena) {
        if (cadena == null || cadena.isEmpty()) return false;
        for (char c : cadena.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }
}
