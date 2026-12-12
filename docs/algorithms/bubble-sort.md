# Bubble Sort (ordenamiento de burbuja)

**Clase:** `BubbleSort<T>` · **Paquete:** `com.khomsi.game.algorithms.sorting`

## Idea
Recorre el arreglo comparando cada par de vecinos. Si están en desorden, los intercambia.
Al terminar cada pasada, el elemento más grande de la parte no ordenada "sube como una burbuja"
hasta su posición final (el extremo derecho). Se repite con un tramo cada vez más corto.

**Optimización incluida:** si una pasada completa no hizo ningún intercambio, el arreglo ya está
ordenado y se termina antes.

## Ejemplo paso a paso: `[5, 2, 4, 1]`
| Pasada | Comparaciones | Resultado |
|---|---|---|
| 1 | (5,2) cambia · (5,4) cambia · (5,1) cambia | `[2, 4, 1, 5]` (el 5 ya está en su sitio) |
| 2 | (2,4) no cambia · (4,1) cambia | `[2, 1, 4, 5]` |
| 3 | (2,1) cambia | `[1, 2, 4, 5]` |

Contadores reales: **6 comparaciones, 5 intercambios, 10 movimientos** (cada intercambio = 2 movimientos).

## Complejidad
| Caso | Tiempo | Cuándo ocurre |
|---|---|---|
| Mejor | O(n) | Datos ya ordenados: una sola pasada, n-1 comparaciones, 0 intercambios |
| Promedio | O(n²) | Datos aleatorios |
| Peor | O(n²) | Datos invertidos: n(n-1)/2 comparaciones y el mismo número de intercambios |

- **Espacio:** O(1) (ordena en el mismo arreglo).
- **Estable:** sí (solo intercambia si el de la izquierda es *estrictamente* mayor).
- **Adaptativo:** sí, gracias a la optimización de terminar sin intercambios.

## Cómo se cuentan las operaciones
- `countComparison()` en cada comparación de vecinos.
- `ArrayOperations.swap(...)` en cada intercambio (suma 1 intercambio y 2 movimientos).

## Preguntas probables del profesor
1. **¿Por qué es O(n²)?** Hay dos bucles anidados: n pasadas y cada una recorre hasta n elementos.
2. **¿Qué hace la bandera `swapped`?** Detecta que ya está ordenado y permite parar; convierte el mejor caso en O(n).
3. **¿Por qué recorre `n - 1 - pass` elementos?** Porque los últimos `pass` elementos ya están en su posición final.
