import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

/**
 * VerificadorPalindromo
 *
 * Determina si una cadena de texto es un palíndromo utilizando
 * una pila y una cola.
 *
 * Estrategia:
 *   - Cola  → conserva el orden original (frente = primer carácter)
 *   - Pila  → invierte el orden (tope = último carácter insertado)
 * Se comparan carácter a carácter; si todos coinciden, es palíndromo.
 */
public class VerificadorPalindromo {

    private final String cadena;

    /**
     * Texto ya limpio (sin espacios, en minúsculas)
     */
    public VerificadorPalindromo(String cadena) {
        this.cadena = cadena;
    }

    /**
     * Verifica si la cadena es palíndromo.
     */
    public boolean verificar() {
        // Pila: LIFO
        Deque<Character> pila = new ArrayDeque<>();
        // Cola: FIFO
        Queue<Character> cola = new ArrayDeque<>();

        // Insertar cada carácter en ambas estructuras
        for (char c : cadena.toCharArray()) {
            pila.push(c);   // push → apila al tope
            cola.offer(c);  // offer → encola al final
        }

        // Comparar: cola entrega orden original, pila entrega orden inverso
        while (!cola.isEmpty()) {
            char delaCola = cola.poll();   // saca del frente (primer carácter)
            char delaPila = pila.pop();    // saca del tope  (último carácter)
            if (delaCola != delaPila) {
                return false;
            }
        }

        return true;
    }
}
