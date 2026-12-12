# Insertion Sort (ordenamiento por inserción)

**Clase:** `InsertionSort<T>` · **Paquete:** `com.khomsi.game.algorithms.sorting`

## Idea
Igual que ordenar cartas en la mano: mantiene una parte izquierda ya ordenada y toma el siguiente
elemento (la *clave*). Desplaza hacia la derecha los elementos mayores que la clave y la coloca en el hueco.

## Ejemplo paso a paso: `[5, 2, 4, 6, 1, 3]`
| i | Clave | Qué pasa | Resultado |
|---|---|---|---|
| 1 | 2 | desplaza el 5 | `[2, 5, 4, 6, 1, 3]` |
| 2 | 4 | desplaza el 5 | `[2, 4, 5, 6, 1, 3]` |
| 3 | 6 | ya es mayor que el 5: no se mueve | `[2, 4, 5, 6, 1, 3]` |
| 4 | 1 | desplaza 6, 5, 4 y 2 | `[1, 2, 4, 5, 6, 3]` |
| 5 | 3 | desplaza 6, 5 y 4 | `[1, 2, 3, 4, 5, 6]` |

Contadores reales: **12 comparaciones, 13 movimientos (9 desplazamientos + 4 colocaciones de la clave), 0 intercambios**.

## Complejidad
| Caso | Tiempo | Cuándo ocurre |
|---|---|---|
| Mejor | O(n) | Datos ordenados: n-1 comparaciones y 0 movimientos |
| Promedio | O(n²) | Aleatorio |
| Peor | O(n²) | Invertido: n(n-1)/2 comparaciones y desplazamientos |

- **Espacio:** O(1).
- **Estable:** sí (se detiene cuando encuentra un elemento *menor o igual* que la clave).
- **Adaptativo:** sí, muy rápido con datos casi ordenados.
- Es la base de **Shell Sort**.

## Cómo se cuentan las operaciones
- `countComparison()` en cada comparación `data[j]` contra la clave.
- `countMove()` en cada desplazamiento y al colocar la clave. La clave solo se escribe si realmente cambió de posición (no se cuenta una escritura inútil). No usa `swap`, por eso los intercambios son 0.

## Preguntas probables del profesor
1. **¿Por qué es el mejor para datos casi ordenados?** Cada elemento se queda casi en su sitio: pocas comparaciones y casi ningún desplazamiento.
2. **¿Qué diferencia hay con Bubble Sort?** Insertion desplaza (1 escritura por elemento movido); Bubble intercambia (2 escrituras).
3. **¿Por qué es estable?** Con elementos iguales se detiene al encontrar uno `<=` a la clave, así que no los adelanta.
