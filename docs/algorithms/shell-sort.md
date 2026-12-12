# Shell Sort

**Clase:** `ShellSort<T>` · **Paquete:** `com.khomsi.game.algorithms.sorting`

## Idea
Es un Insertion Sort mejorado. Insertion Sort es lento porque mueve los elementos de a una posición.
Shell Sort primero ordena elementos **separados por un salto (gap)**, así los elementos grandes viajan
rápido hacia la derecha. Luego reduce el salto hasta llegar a 1 (un Insertion Sort normal, pero sobre un
arreglo que ya está casi ordenado, donde Insertion Sort es muy rápido).

**Secuencia de saltos usada: Knuth** → 1, 4, 13, 40, 121, ... (cada valor = 3 · anterior + 1).
Se empieza por el mayor salto menor que n/3 y se divide entre 3 hasta llegar a 1.

## Ejemplo paso a paso: `[9, 8, 7, 6, 5, 4, 3, 2, 1, 0]` (n = 10 → saltos 4 y 1)
1. **Salto 4:** se ordenan por separado las posiciones (0,4,8), (1,5,9), (2,6) y (3,7):
   `[9,5,1]→[1,5,9]`, `[8,4,0]→[0,4,8]`, `[7,3]→[3,7]`, `[6,2]→[2,6]`.
   Resultado: `[1, 0, 3, 2, 5, 4, 7, 6, 9, 8]` (ya está casi ordenado).
2. **Salto 1:** Insertion Sort normal; solo corrige los pares vecinos. Resultado: `[0, 1, ..., 9]`.

Contadores reales: **21 comparaciones, 24 movimientos**. (Insertion Sort sobre este mismo arreglo
invertido haría 45 comparaciones.)

## Complejidad
| Caso | Tiempo |
|---|---|
| Mejor | cercano a O(n log n) (datos ordenados) |
| Promedio | depende de la secuencia; con Knuth en la práctica entre O(n^1.25) y O(n^1.5) |
| Peor | O(n^1.5) con la secuencia de Knuth |

- **Espacio:** O(1).
- **Estable:** **no** (los saltos largos pueden cambiar el orden de elementos iguales).
- **Adaptativo:** sí (con datos ordenados no desplaza nada).

## Cómo se cuentan las operaciones
Igual que Insertion Sort: `countComparison()` por comparación y `countMove()` por desplazamiento y colocación de la clave.
No usa `swap`, así que los intercambios son 0.

## Decisión de diseño (para defender)
Se eligió la secuencia de Knuth y no la original de Shell (n/2, n/4, ...) porque la original tiene peor caso O(n²)
cuando n es potencia de 2; Knuth garantiza O(n^1.5).

## Preguntas probables del profesor
1. **¿Por qué es más rápido que Insertion Sort?** Porque mueve elementos grandes distancias con cada desplazamiento; al llegar al salto 1 el arreglo ya está casi ordenado.
2. **¿Qué pasa si el salto es siempre 1?** Se convierte exactamente en Insertion Sort.
3. **¿Por qué no es estable?** Un elemento puede saltar por encima de otro igual cuando el salto es mayor que 1.
