# Definiciones de métricas (contrato del equipo)

Todos los algoritmos cuentan las operaciones **de la misma forma**. Si una definición cambia,
cambia para todos (se discute en un Pull Request, no se cambia por separado).

| Métrica | Se cuenta cuando... | Dónde se registra |
|---|---|---|
| Comparación | se comparan dos elementos entre sí (un `comparator.compare(...)`) | `counter.countComparison()` |
| Intercambio (swap) | se permutan dos posiciones del arreglo | `ArrayOperations.swap(...)` |
| Movimiento (move) | se escribe un valor en una posición del arreglo | `counter.countMove()` |

Reglas importantes:

- Un intercambio cuenta **1 swap y 2 moves** (lo hace `OperationCounter.countSwap()` automáticamente).
- Los desplazamientos de Insertion Sort, las copias de Merge Sort y la colocación de la clave
  cuentan 1 move cada una.
- Las variables temporales (`temp`, `key`) **no** cuentan como movimientos.
- Las búsquedas solo cuentan comparaciones.
- Usar siempre `ArrayOperations.swap(...)` para intercambiar, nunca escribir el intercambio a mano.
- El `OperationCounter` que recibe un algoritmo nunca es `null`.

Cada algoritmo se prueba extendiendo `AbstractSortAlgorithmTest` (ver su comentario).
