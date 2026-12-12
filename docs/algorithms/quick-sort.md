# Quick Sort (ordenamiento rápido)

**Clase:** `QuickSort<T>` · **Paquete:** `com.khomsi.game.algorithms.sorting`

## Idea: divide y vencerás
1. Elige un **pivote**.
2. **Particiona:** coloca los elementos menores que el pivote a su izquierda y el resto a su derecha. El pivote queda en su posición final.
3. Ordena recursivamente la parte izquierda y la derecha.

## Decisiones de diseño (para defender)
| Decisión | Por qué |
|---|---|
| **Pivote = mediana de tres** (primero, medio, último) | Con "último elemento" como pivote, los datos ordenados o invertidos producen el peor caso O(n²). La mediana de tres lo evita. |
| **Partición de Lomuto** | Es la más fácil de explicar: un solo índice `boundary` separa los menores. |
| **Recursión solo en el lado menor** y un bucle `while` para el lado mayor | La profundidad de recursión es como máximo ≈ log₂(n): no hay `StackOverflowError` con 10 000 o más elementos. |

## Ejemplo: primera partición de `[4, 2, 7, 1, 5]`
1. Mediana de tres: primero=4, medio=7, último=5 → mediana = 5, que queda como pivote en el extremo derecho: `[4, 2, 7, 1, 5]`.
2. Recorre comparando con el pivote 5: 4 < 5 ✔, 2 < 5 ✔, 7 < 5 ✘, 1 < 5 ✔ → el 1 se intercambia con el 7: `[4, 2, 1, 7, 5]`.
3. El pivote se intercambia con la primera posición "mayor": `[4, 2, 1, 5, 7]`. El 5 queda en su lugar definitivo (posición 3).
4. Se repite con `[4, 2, 1]` y con `[7]`.

Contadores reales de todo el ordenamiento: **12 comparaciones, 9 intercambios, 18 movimientos**.

## Complejidad
| Caso | Tiempo | Cuándo |
|---|---|---|
| Mejor | O(n log n) | Pivote divide en mitades parecidas |
| Promedio | **O(n log n)** | Datos aleatorios |
| Peor | O(n²) | Pivote siempre extremo. Con mediana de tres es muy raro con datos reales, pero posible con datos construidos a propósito; también ocurre con un arreglo lleno de elementos iguales (Lomuto los manda todos al mismo lado). |

- **Espacio:** O(log n) por la recursión (ordena en el mismo arreglo, sin arreglo auxiliar).
- **Estable:** **no** (los intercambios de la partición alteran el orden de elementos iguales).

## Cómo se cuentan las operaciones
- `countComparison()` en cada comparación contra el pivote **y** en la selección de la mediana de tres.
- `ArrayOperations.swap(...)` en cada intercambio. Si los dos índices son iguales no se intercambia ni se cuenta (no hace nada).

## Preguntas probables del profesor
1. **¿Cuál es el peor caso y cómo lo evitaron?** Pivote siempre el menor o el mayor → O(n²). Se evita con mediana de tres.
2. **¿Por qué no desborda la pila?** Se recursa solo sobre la parte más pequeña; la grande se procesa en un bucle.
3. **¿Por qué es tan rápido en la práctica si no es estable ni usa memoria extra?** Trabaja en el mismo arreglo, con buen uso de la memoria caché, y pocas operaciones por elemento.
4. **¿Qué pasa con muchos elementos repetidos?** Con Lomuto puede degradarse; una alternativa es la partición en tres vías (menores, iguales, mayores).
