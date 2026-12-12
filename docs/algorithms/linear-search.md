# Búsqueda lineal (secuencial)

**Clase:** `LinearSearch<T>` · **Paquete:** `com.khomsi.game.algorithms.searching`

## Idea
Revisa los elementos uno por uno, desde el primero, hasta encontrar el buscado o llegar al final.
Devuelve la posición (índice) o `-1` si no existe.

## Ejemplo: buscar el `4` en `[9, 1, 8, 4, 2]`
Compara 9 ✘, 1 ✘, 8 ✘, 4 ✔ → devuelve el índice **3** tras **4 comparaciones**.
Si buscara el `100`: compara los 5 elementos y devuelve **-1**.

## Complejidad
| Caso | Comparaciones | Tiempo |
|---|---|---|
| Mejor | 1 (está en la primera posición) | O(1) |
| Promedio | ≈ n / 2 | O(n) |
| Peor | n (último elemento o no existe) | O(n) |

- **Espacio:** O(1).
- **Requisito:** ninguno. Funciona con datos **desordenados**.

## Cómo se cuentan las operaciones
Solo comparaciones: `countComparison()` por cada elemento revisado.

## Uso en el juego
`Player.searchItemInventory(String)` ya hace una búsqueda lineal por nombre en el inventario (devuelve `999` si no lo encuentra).
Con un inventario de máximo 24 objetos y sin orden, la búsqueda lineal es la opción correcta.

## Preguntas probables del profesor
1. **¿Cuándo usar lineal y cuándo binaria?** Lineal si los datos no están ordenados o son pocos; binaria si ya están ordenados y son muchos.
2. **¿Qué devuelve si hay elementos repetidos?** El índice de la primera aparición.
