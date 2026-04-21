import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

/**
 * VerificadorCapicua
 *
 * Determina si una cadena de dígitos es un número capicúa utilizando
 * una pila y una cola.
 *
 * La lógica es idéntica a la de palíndromo, pero aplicada a números.
 * Se reutiliza la misma estrategia: cola conserva orden, pila invierte.
 */
public class VerificadorCapicua {

    private final String numero;

    /**
     * Cadena de dígitos ya limpia
     */
    public VerificadorCapicua(String numero) {
        this.numero = numero;
    }

    /**
     * Verifica si el número es capicúa.
     */
    public boolean verificar() {
        // Pila: LIFO
        Deque<Character> pila = new ArrayDeque<>();
        // Cola: FIFO
        Queue<Character> cola = new ArrayDeque<>();

        // Insertar cada dígito en ambas estructuras
        for (char c : numero.toCharArray()) {
            pila.push(c);   // apila (el último dígito quedará al tope)
            cola.offer(c);  // encola (el primer dígito saldrá primero)
        }

        // Comparar dígito a dígito: orden original vs orden inverso
        while (!cola.isEmpty()) {
            char delaCola = cola.poll();  // primer dígito restante
            char delaPila = pila.pop();   // último dígito restante
            if (delaCola != delaPila) {
                return false;
            }
        }

        return true;
    }
}
