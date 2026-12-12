# Guía del módulo de benchmarking

El benchmark es **independiente del juego**: no abre ninguna ventana ni usa `GameManager`.
Código: `src/main/java/com/khomsi/game/benchmark/`.

## Cómo ejecutarlo (desde la raíz del proyecto, en PowerShell)
```powershell
mvn clean compile
java -cp target\classes com.khomsi.game.benchmark.BenchmarkApplication --quick   # prueba rápida (1 segundo)
java -cp target\classes com.khomsi.game.benchmark.BenchmarkApplication           # completo (unos 10-30 segundos)
```
El resultado se guarda en `results\benchmark_results.csv`. Para otro archivo: `--output ruta\archivo.csv`.

## Qué se mide
- **6 algoritmos** × **4 tamaños** (10, 100, 1 000, 10 000) × **5 tipos de datos** = **120 casos**.
- Cada caso se repite **5 veces** (modo completo) y antes se hace **1 ejecución de calentamiento** que no se guarda.
- Tipos de datos: `sorted`, `reversed`, `random`, `repeated` (muchos valores repetidos), `nearly_sorted` (ordenado con ~5 % de posiciones cambiadas).

## Por qué la comparación es justa
- Para cada (tipo, tamaño) se genera **un solo arreglo maestro** con una semilla fija; todos los algoritmos reciben **una copia idéntica**.
- Solo se cronometra la llamada a `sort(...)` con `System.nanoTime()`; copiar el arreglo no cuenta.
- Después de cada ordenamiento se verifica que el resultado esté ordenado; si no, el benchmark se detiene con un error.
- Se usa siempre el mismo comparador (`Comparator.naturalOrder()`), sobre `Integer[]`.

## Columnas del CSV
| Columna | Significado |
|---|---|
| `algorithm` | Nombre del algoritmo |
| `dataset_type` | Tipo de datos |
| `size` | Cantidad de elementos |
| `run` | Número de repetición (1 a 5) |
| `time_ns` | Tiempo en nanosegundos |
| `comparisons` | Comparaciones entre elementos |
| `swaps` | Intercambios de dos posiciones |
| `moves` | Escrituras en el arreglo (un intercambio cuenta 2) |

Las **operaciones son idénticas en las 5 repeticiones** (son deterministas); el **tiempo varía** un poco por el JIT y el recolector de basura.
Por eso las gráficas usan la **mediana** de las repeticiones.

## Gráficas
```powershell
pip install matplotlib
python scripts\plot_results.py
```
Crea `results\charts\time.png`, `comparisons.png` y `moves.png`. Cada imagen tiene un gráfico por tipo de datos, con escala logarítmica en ambos ejes.
También se puede abrir el CSV en Excel y hacer tablas dinámicas.

## Cómo interpretar los resultados (ideas para la defensa)
- **Comparaciones y movimientos** muestran el costo *teórico* y no dependen de la computadora; el **tiempo** depende de la máquina, del JIT y del `OperationCounter` (contar también cuesta tiempo, igual para todos).
- En 10 000 elementos aleatorios, Bubble y Selection hacen ≈ 50 millones de comparaciones (n²/2); Merge y Quick, unos 120 000-150 000 (n log n).
- Con datos **ordenados**, Bubble e Insertion hacen solo n-1 comparaciones (mejor caso O(n)); Selection sigue haciendo n²/2.
- Con tamaño 10 las diferencias de tiempo son ruido: los tiempos son de microsegundos.
- Merge Sort tiene **0 intercambios** pero muchos movimientos (copias al arreglo auxiliar).
