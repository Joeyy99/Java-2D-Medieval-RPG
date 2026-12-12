# Búsqueda binaria

**Clase:** `BinarySearch<T>` · **Paquete:** `com.khomsi.game.algorithms.searching`

## Idea
Mira el elemento del **medio**. Si es el buscado, termina. Si el buscado es mayor, descarta la mitad izquierda;
si es menor, descarta la mitad derecha. En cada paso el rango se **reduce a la mitad**.

## Requisito (muy importante)
El arreglo debe estar **ordenado** con el mismo criterio con el que se busca. En datos desordenados el resultado no es confiable.
Por eso la clase declara `requiresSortedData() = true`.

## Ejemplo: buscar el `1` en `[1, 2, 3, ..., 15]`
| Paso | low | high | mid | Valor en mid | Decisión |
|---|---|---|---|---|---|
| 1 | 0 | 14 | 7 | 8 | 1 < 8 → buscar a la izquierda |
| 2 | 0 | 6 | 3 | 4 | 1 < 4 → izquierda |
| 3 | 0 | 2 | 1 | 2 | 1 < 2 → izquierda |
| 4 | 0 | 0 | 0 | 1 | ✔ encontrado, índice 0 |

**4 comparaciones** para 15 elementos (la búsqueda lineal necesitaría 1 en este caso, pero 15 si fuera el último).

## Complejidad
| Caso | Tiempo |
|---|---|
| Mejor | O(1) (el elemento está justo en el medio) |
| Promedio / Peor | **O(log n)** ≈ log₂(n) comparaciones |

Ejemplos: 1 000 elementos → ≈ 10 comparaciones; 1 000 000 → ≈ 20.
- **Espacio:** O(1) (versión iterativa).

## Cómo se cuentan las operaciones
Una sola comparación por vuelta del bucle (`compare` se guarda en `result` y se decide con eso): `countComparison()` una vez por iteración.

## Detalle de código
`mid = low + (high - low) / 2` en vez de `(low + high) / 2` para evitar desbordamiento de enteros con arreglos muy grandes.

## Lineal vs binaria
| | Lineal | Binaria |
|---|---|---|
| ¿Necesita datos ordenados? | No | **Sí** |
| Tiempo | O(n) | O(log n) |
| Costo oculto | Ninguno | Ordenar antes (O(n log n)) si no están ordenados |

Si se va a buscar **una sola vez** en datos desordenados, ordenar y luego buscar es más caro que buscar linealmente.
La binaria compensa cuando se hacen **muchas búsquedas** sobre los mismos datos.

## Preguntas probables del profesor
1. **¿Qué pasa si el arreglo no está ordenado?** Puede descartar la mitad donde estaba el elemento y devolver `-1` incorrectamente.
2. **¿Por qué es O(log n)?** Cada comparación elimina la mitad de los elementos restantes.
3. **¿Y si hay elementos repetidos?** Devuelve la posición de alguno de ellos (no necesariamente el primero).
