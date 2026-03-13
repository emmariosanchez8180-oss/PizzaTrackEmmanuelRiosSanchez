
/**
 * Implementación manual de una Pila usando una lista ligada.
 * La pila mantiene una referencia al nodo superior (tope).
 */
public class PilaPizza {

    private Nodo tope; // puntero al nodo superior de la pila

    public PilaPizza() {
        tope = null;
    }

    // Verifica si la pila está vacía
    public boolean isEmpty() {
        return tope == null;
    }

    // Inserta una pizza en el tope de la pila
    public void push(Pizza pizza) {
        Nodo nuevo = new Nodo(pizza);

        // El nuevo nodo apunta al antiguo tope
        nuevo.siguiente = tope;

        // El tope ahora será el nuevo nodo
        tope = nuevo;
    }

    // Retira la pizza del tope y la devuelve
    public Pizza pop() {
        if (isEmpty()) {
            return null;
        }

        Pizza dato = tope.dato;

        // El tope se mueve al siguiente nodo
        tope = tope.siguiente;

        return dato;
    }

    // Permite ver la pizza en el tope sin retirarla
    public Pizza peek() {
        if (isEmpty()) {
            return null;
        }
        return tope.dato;
    }
}

