# Ranking (leaderboard) al morir

Cuando el jugador muere, el juego muestra una **tabla de posiciones** con 10 jugadores ficticios fijos y las partidas
del jugador real. La tabla se **ordena** y la posición del jugador se **busca** con los algoritmos propios del proyecto.

## Cómo se calcula el puntaje
`puntaje = enemigos × 100 + casillas caminadas ÷ 10 + monedas × 10 + (nivel − 1) × 100`

- Matar enemigos es lo que más puntos da (rápido de ver en una demostración corta).
- Caminar solo suma unos pocos puntos: **1 punto cada 10 casillas nuevas** (la división es entera).
- El tiempo de la partida se muestra en la tabla y sirve para desempatar (gana quien jugó más).

## Dónde se usan los algoritmos
| Qué | Algoritmo | Detalle |
|---|---|---|
| Ordenar la tabla (mayor puntaje primero) | Uno de los 6, elegible con **T** | Se ordena siempre desde la **misma lista desordenada** (10 ficticios + partidas del jugador), así se comparan las operaciones |
| Encontrar la posición del jugador | **Búsqueda binaria** | Funciona porque la tabla ya está ordenada con el mismo comparador |
| Comparar | **Búsqueda lineal** | Se muestra al lado cuántas comparaciones habría necesitado |

Los empates se rompen por más tiempo, luego nombre y luego número de partida, así **dos entradas distintas nunca empatan**:
el orden final es el mismo con cualquier algoritmo, incluso los no estables, y la búsqueda binaria puede encontrar una entrada exacta.

## Partes del código (paquete `com.khomsi.game.leaderboard`)
| Clase | Responsabilidad |
|---|---|
| `LeaderboardEntry` | Una fila: nombre, nivel, enemigos, tiempo, puntaje y número de partida |
| `LeaderboardComparators` | Orden de la tabla (puntaje descendente y desempates) |
| `LeaderboardData` | Los 10 jugadores ficticios (se pueden editar nombres y puntajes) |
| `ScoreTracker` | Cuenta enemigos y casillas y calcula el puntaje. No depende de las clases del juego |
| `Leaderboard` | Junta los datos, ordena con el algoritmo elegido, busca la posición y guarda las partidas de la sesión |
| `LeaderboardRenderer` | Dibuja la pantalla (parte 3) |

## Se hace en tres partes consecutivas
1. **Núcleo** (esta parte): clases y pruebas. No modifica ningún archivo del juego.
2. **Puntaje en el juego**: llamadas desde `Player` (matar y caminar) y `GameManager` (reinicio y línea de puntaje en F9).
3. **Pantalla**: se dibuja al morir y se maneja con el teclado.

## Notas
- La tabla se guarda solo mientras el juego está abierto: al cerrarlo vuelve a empezar.
- Las partidas del jugador se llaman "YOU 1", "YOU 2"... y la última aparece resaltada.
