
/**
 * Clase Pizza
 * Representa el objeto que será almacenado dentro de la pila.
 * Cada pizza tiene un nombre y un arreglo fijo de 3 ingredientes.
 */
public class Pizza {
    private String nombre;
    private String[] ingredientes; // arreglo fijo de tamaño 3

    // Constructor que recibe el nombre y el arreglo de ingredientes
    public Pizza(String nombre, String[] ingredientes) {
        this.nombre = nombre;
        this.ingredientes = new String[3];
        for (int i = 0; i < 3; i++) {
            this.ingredientes[i] = ingredientes[i];
        }
    }

    public String getNombre() {
        return nombre;
    }

    public String[] getIngredientes() {
        return ingredientes;
    }

    @Override
    public String toString() {
        return "Pizza: " + nombre + 
               " | Ingredientes: " + ingredientes[0] + ", " + ingredientes[1] + ", " + ingredientes[2];
    }
}
