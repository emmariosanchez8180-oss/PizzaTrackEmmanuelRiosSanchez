
# Pizza-Track 🍕

Proyecto en Java que simula el sistema de gestión de pedidos de una pizzería utilizando **pilas implementadas manualmente con listas ligadas**.

## Estructura del Proyecto

- Pizza.java → Modelo de datos de la pizza.
- Nodo.java → Nodo de la lista ligada.
- PilaPizza.java → Implementación manual de la pila.
- GestionPedidos.java → Sistema principal con menú.

## Funcionamiento del Sistema

El sistema utiliza **dos pilas**:

1️⃣ **Pila Principal (Undo)**  
Contiene los pedidos activos registrados.

2️⃣ **Pila Secundaria (Redo)**  
Contiene los pedidos que han sido deshechos.

## Lógica de los Punteros

Cada nodo contiene:

- `Pizza dato` → el objeto pizza almacenado.
- `Nodo siguiente` → referencia al siguiente nodo.

Ejemplo visual:

tope → [Pizza3 | * ] → [Pizza2 | * ] → [Pizza1 | null]

Cuando se ejecuta **push()**:

1. Se crea un nuevo nodo.
2. El nodo apunta al antiguo tope.
3. El tope se actualiza al nuevo nodo.

Cuando se ejecuta **pop()**:

1. Se guarda la pizza del tope.
2. El tope se mueve al nodo siguiente.
3. Se devuelve la pizza.

## Compilación en VS Code

Abrir la carpeta y ejecutar en terminal:

```bash
javac *.java
java GestionPedidos
```

## Menú del Sistema

1 Registrar pizza  
2 Deshacer pedido (Undo)  
3 Rehacer pedido (Redo)  
4 Mostrar pedido actual  
0 Salir
