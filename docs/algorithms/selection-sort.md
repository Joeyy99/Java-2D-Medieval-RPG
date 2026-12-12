# Selection Sort (ordenamiento por selección)

**Clase:** `SelectionSort<T>` · **Paquete:** `com.khomsi.game.algorithms.sorting`

## Idea
Divide el arreglo en una parte ordenada (izquierda) y otra sin ordenar (derecha). En cada paso busca
el **menor** elemento de la parte sin ordenar y lo intercambia con el primero de esa parte.
Hace como máximo **n - 1 intercambios**, muy pocos comparado con Bubble Sort.

## Ejemplo paso a paso: `[64, 25, 12, 22, 11]`
| Paso | Mínimo encontrado | Resultado |
|---|---|---|
| i=0 | 11 (posición 4) | `[11, 25, 12, 22, 64]` |
| i=1 | 12 (posición 2) | `[11, 12, 25, 22, 64]` |
| i=2 | 22 (posición 3) | `[11, 12, 22, 25, 64]` |
| i=3 | 25 (ya está en su lugar: no se intercambia) | `[11, 12, 22, 25, 64]` |

Contadores reales: **10 comparaciones, 3 intercambios, 6 movimientos**.

## Complejidad
| Caso | Tiempo |
|---|---|
| Mejor / Promedio / Peor | **O(n²)** siempre: n(n-1)/2 comparaciones, aunque el arreglo ya esté ordenado |

- **Intercambios:** a lo sumo n - 1 (O(n)). Es su ventaja cuando mover datos es caro.
- **Espacio:** O(1).
- **Estable:** **no** (el intercambio a larga distancia puede cambiar el orden de elementos iguales).
- **Adaptativo:** no (hace las mismas comparaciones con cualquier dato).

## Cómo se cuentan las operaciones
- `countComparison()` en cada comparación contra el mínimo actual.
- Solo se hace `swap` si el mínimo no está ya en su posición (intercambiar un elemento consigo mismo no hace nada, así que no se cuenta).

## Preguntas probables del profesor
1. **¿Por qué en un arreglo ya ordenado tarda lo mismo?** Siempre debe recorrer toda la parte sin ordenar para estar seguro de cuál es el mínimo.
2. **¿Cuándo conviene sobre Bubble Sort?** Cuando escribir/mover elementos es costoso: hace O(n) intercambios frente a O(n²).
3. **¿Por qué no es estable?** Ejemplo: `[2a, 2b, 1]` → el 1 intercambia con `2a` y queda `[1, 2b, 2a]`: los 2 cambiaron de orden.
