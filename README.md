
# trabajo: Pizza-Track por Emmanuel Ríos sánchez  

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

## Menú del Sistema

1 Registrar pizza  
2 Deshacer pedido (Undo)  
3 Rehacer pedido (Redo)  
4 Mostrar pedido actual  
0 Salir

## Sustentación de código

En el siguiente enlace se presenta la sustentación del código del proyecto, donde se explica la lógica de push(), pop() y demuestra el ciclo Undo/Redo.

[Sustentación del código](https://drive.google.com/file/d/1I8R4SZvKeGWD8XpvAC4Ycsa4WjQ6E5z3/view?usp=sharing) 

## Imagen de la consola y programa ejecutado

[Ver imagen de la consola y del programa ejecutado](https://drive.google.com/file/d/1ma0Wv3Ml94lAZpYiTIFjTA0-8VVHTkCL/view?usp=sharing) 