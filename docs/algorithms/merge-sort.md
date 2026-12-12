# Merge Sort (ordenamiento por mezcla)

**Clase:** `MergeSort<T>` · **Paquete:** `com.khomsi.game.algorithms.sorting`

## Idea: divide y vencerás
1. **Dividir:** parte el arreglo en dos mitades.
2. **Vencer:** ordena cada mitad con el mismo algoritmo (recursión). Un arreglo de 0 o 1 elemento ya está ordenado.
3. **Combinar (merge):** mezcla las dos mitades ordenadas en una sola, tomando siempre el menor de los dos primeros elementos.

Usa un arreglo auxiliar `aux` (se crea una sola vez y se reutiliza).

## Ejemplo paso a paso: `[38, 27, 43, 3]`
```
[38, 27, 43, 3]
   /           \
[38, 27]     [43, 3]        <- dividir
 /    \       /    \
[38] [27]   [43]  [3]       <- un elemento: ya ordenado
 \    /       \    /
[27, 38]     [3, 43]        <- mezclar
      \       /
   [3, 27, 38, 43]          <- mezclar
```
Contadores reales: **5 comparaciones, 16 movimientos, 0 intercambios**.

## Complejidad
| Caso | Tiempo |
|---|---|
| Mejor / Promedio / Peor | **O(n log n)** siempre |

- Hay log₂(n) niveles de división y en cada nivel se procesan los n elementos.
- **Espacio:** **O(n)** (el arreglo auxiliar) + O(log n) de recursión.
- **Estable:** sí (si hay empate toma el elemento de la **izquierda**).
- **Adaptativo:** no en esta versión (hace casi el mismo trabajo aunque esté ordenado).

## Cómo se cuentan las operaciones
- `countComparison()` por cada comparación al mezclar (no se cuenta cuando una mitad ya se agotó).
- `countMove()` por cada copia al arreglo auxiliar **y** por cada escritura de vuelta al arreglo original.
  Por eso Merge Sort tiene muchos movimientos (≈ 2 · n · log n) pero **0 intercambios**.

## Preguntas probables del profesor
1. **¿Por qué siempre O(n log n)?** La división siempre es por la mitad, sin importar los datos.
2. **¿Cuál es su desventaja?** Necesita memoria extra O(n).
3. **¿Cuándo es preferible a Quick Sort?** Cuando se necesita estabilidad o un tiempo garantizado (sin peor caso O(n²)).
4. **¿Por qué `mid = low + (high - low) / 2`?** Evita el desbordamiento de enteros que podría ocurrir con `(low + high) / 2`.
