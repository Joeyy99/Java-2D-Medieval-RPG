# Análisis del algoritmo A* existente en Tiny Adventure

**Archivos:** `ai/PathFinder.java`, `ai/Node.java`, `entity/Entity.java` (método `searchPath`, ~línea 488),
`tiles/TileManager.java` (dibujo del camino en modo debug).

> Este análisis es de **solo lectura**: no se modifica `PathFinder`. Es el componente académico de búsqueda de caminos.
> Se reutiliza el código existente en lugar de duplicarlo.

## 1. Qué problema resuelve
Dado un punto de inicio y una meta en el mapa (una cuadrícula de **50 × 50 casillas** de 48 px, `GameManager.maxWorldCol/maxWorldRow`),
encontrar un camino de casillas que evite los obstáculos. Lo usan los enemigos para perseguir al jugador y algunos NPC para ir a un destino.

## 2. Estructuras de datos
| Estructura | Tipo | Función |
|---|---|---|
| `nodes` | `Node[50][50]` | Una `Node` por casilla del mapa (se crean una sola vez) |
| `Node` | clase | `col`, `row`, `parent`, `gCost`, `hCost`, `fCost`, y banderas `solid`, `open`, `checked` |
| `openList` | `ArrayList<Node>` | Nodos descubiertos pendientes de explorar (la "frontera") |
| `pathList` | `ArrayList<Node>` | Camino final, desde el primer paso hasta la meta |
| `PathFinder` | una instancia | Está en `GameManager.pathFinder` y la comparten todas las entidades |

## 3. Cómo funciona (paso a paso)
1. **`setNodes(startCol, startRow, goalCol, goalRow)`**: reinicia todos los nodos (`resetNodes`), marca como `solid` las casillas con colisión y las
   casillas con tiles interactivos destructibles, y calcula costos para todas las casillas.
2. **Costos** (`getCost`): `gCost` = |col − colInicio| + |fila − filaInicio|; `hCost` = |col − colMeta| + |fila − filaMeta| (distancia Manhattan);
   `fCost = gCost + hCost`.
3. **`search()`** (máximo **500 pasos**): saca el nodo actual de `openList`, lo marca `checked`, abre sus 4 vecinos (arriba, izquierda, derecha, abajo; sin diagonales)
   asignándoles `parent = nodo actual`, y elige como siguiente el nodo de `openList` con menor `fCost` (si empatan, el de menor `gCost`).
   Termina al llegar a la meta, al vaciarse `openList` o al pasar 500 pasos.
4. **`trackThePath()`**: recorre los `parent` desde la meta hasta el inicio y llena `pathList`.

## 4. Cómo lo usan NPC y enemigos
```
Entity.update()  ->  setAction()  ->  searchPath(goalCol, goalRow, reachDestination)
```
- En cada `update()` (60 por segundo) que no esté en retroceso ni atacando, la entidad llama a `setAction()`. Si tiene `onPath = true`, llama a `searchPath`.
- `searchPath` convierte la posición de la entidad a casilla, ejecuta `setNodes` + `search`, toma **solo el primer nodo** de `pathList` y decide la dirección
  (`up`, `down`, `left`, `right`) comparando su hitbox con esa casilla. El movimiento real lo hace el resto del motor.
- **Enemigos que persiguen al jugador** (`reachDestination = false`): `MobOrc`, `MobSlime`, `MobSlimeBlue`, `MobMushroom`, `MobChestMimic`.
  Activan y desactivan `onPath` con `checkStartChasing` / `checkStopChasing` (distancia y probabilidad).
- **NPC que van a un destino fijo** (`reachDestination = true`): `NpcWomanW` (meta 14, 28) y `NpcTutorialMan`; al llegar ponen `onPath = false`.
- **Visualización:** con **F9** (modo debug) `TileManager` pinta el camino calculado en celeste. Sirve para demostrarlo en vivo.

## 5. Complejidad
Sea V = número de casillas (50 × 50 = 2 500) y n = tamaño de `openList`.

| Parte | Tiempo | Comentario |
|---|---|---|
| `resetNodes` | O(V) | Reinicia las 2 500 casillas **en cada búsqueda** |
| `setNodes` | O(V · K) | K = 50 (tiles interactivos por mapa): ≈ 125 000 iteraciones por búsqueda, porque el bucle de tiles interactivos está dentro del recorrido de la cuadrícula |
| Elegir el mejor nodo | O(n) por paso | Recorre toda `openList` (búsqueda lineal del mínimo); y `openList.remove` también es O(n) |
| `search` completo | O(P · n), con P ≤ 500 pasos | En el peor caso O(V²) si no hubiera tope de pasos |
| `trackThePath` | O(L²) | `pathList.add(0, ...)` desplaza toda la lista; L = largo del camino |
| **Espacio** | **O(V)** | La cuadrícula de nodos |

Comparación con A* clásico: con una **cola de prioridad (montículo binario)** el costo de la búsqueda sería O(V log V) en el peor caso.
Aquí la "cola de prioridad" es una lista recorrida linealmente.

## 6. Observaciones y limitaciones encontradas
1. **`gCost` no es el costo del camino recorrido.** En A* clásico `g` es el costo acumulado desde el inicio **siguiendo el camino**; aquí se calcula como la
   distancia Manhattan directa desde el inicio. Por eso, dentro del rectángulo que forman el inicio y la meta, `f = g + h` vale lo mismo para todas las casillas y el algoritmo
   se comporta más como una búsqueda guiada parecida a BFS (el desempate por menor `gCost` favorece las casillas cercanas al inicio). **No se garantiza que el camino sea el más corto.**
2. **No hay reevaluación de padres:** un nodo conserva el `parent` con el que se abrió por primera vez, aunque luego aparezca un camino mejor.
3. **Tope de 500 pasos:** para metas muy lejanas la búsqueda se corta y devuelve `false` (el enemigo simplemente deja de perseguir).
4. **Se recalcula todo en cada frame** y por cada entidad con `onPath`: reinicio completo de la cuadrícula y búsqueda desde cero, aunque la meta no haya cambiado mucho.
5. **Posible `IndexOutOfBoundsException`:** en `searchPath`, el bloque `if (reachDestination)` lee `pathList.get(0)` aunque la búsqueda haya fallado
   (lista vacía). Afecta solo a los NPC con `reachDestination = true`. *(Deducido leyendo el código; no se reprodujo en ejecución.)*
6. `bestNodeFCost` empieza en 999: es suficiente para un mapa de 50 × 50 (el f máximo es menor), pero es un número fijo escrito en el código.

## 7. ¿Se puede usar como parte del componente académico?
**Sí, tal cual.** Recomendación: no duplicar ni reescribir `PathFinder`. El aporte académico es:
- este análisis (estructuras, complejidad, interacción con el juego y limitaciones);
- una demostración en vivo con **F9** mostrando el camino de un enemigo hacia el jugador;
- la comparación teórica con A* clásico (montículo binario, `g` acumulado, reevaluación de padres) como mejora propuesta.

Mejoras posibles (solo propuestas, no se implementan para no alterar el juego original): cola de prioridad con montículo binario,
`g` acumulado, reutilizar el camino varios frames en lugar de recalcular en cada `update()`.

## 8. Relación con los algoritmos del proyecto
- Elegir el nodo de menor `fCost` en `openList` es una **búsqueda lineal del mínimo** (como una pasada de Selection Sort).
- Reemplazar esa lista por un montículo binario sería aplicar una estructura que ordena parcialmente los datos (idea cercana a Heap Sort).
