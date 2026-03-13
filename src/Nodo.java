
/**
 * Nodo de la lista ligada.
 * Cada nodo almacena una Pizza y una referencia (puntero) al siguiente nodo.
 */
public class Nodo {
    Pizza dato;
    Nodo siguiente;

    public Nodo(Pizza dato) {
        this.dato = dato;
        this.siguiente = null; // inicialmente no apunta a ningún nodo
    }
}
