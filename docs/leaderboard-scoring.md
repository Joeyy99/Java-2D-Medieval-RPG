# Puntaje en el juego (parte 2 del ranking)

Esta parte conecta el `ScoreTracker` (ya creado en la parte 1) con el juego. No cambia ninguna mecánica: solo **cuenta**.

## Cambios en archivos originales
| Archivo | Cambio | Motivo |
|---|---|---|
| `entity/player/Player.java` | `scoreTracker.addKill()` dentro de `damageMob`, justo después de subir de nivel si corresponde | Es el único lugar donde el jugador mata a un enemigo (espada y proyectiles) |
| `entity/player/Player.java` | `scoreTracker.onPlayerMoved(columna, fila)` después de moverse | Cuenta una casilla cada vez que el jugador entra en una casilla distinta |
| `main/GameManager.java` | Campo `scoreTracker` | Que el juego tenga un contador compartido |
| `main/GameManager.java` | `scoreTracker.reset(...)` al final de `resetGame` y en `resetTimer` | Cada vez que empieza una partida nueva (por ejemplo con *Retry*), los puntos vuelven a cero |
| `main/GameManager.java` | Una línea `Score: ... (kills ..., tiles ...)` en el texto de depuración (F9) | Ver cómo suben los puntos mientras se juega |

## Cómo probarlo jugando
1. Entrar al juego y pulsar **F9** (modo depuración). Arriba del texto de depuración, a la izquierda, aparece `Score: 0 (kills 0, tiles 0)`.
2. Caminar: las casillas suben; el puntaje sube 1 punto cada 10 casillas.
3. Matar un enemigo: el puntaje sube 100 y `kills` aumenta.
4. Recoger monedas o subir de nivel: el puntaje sube (10 por moneda, 100 por nivel ganado).
5. Morir y elegir *Retry*: el contador vuelve a 0.

## Detalles para defender
- Una casilla es `(posición + área sólida) / tamaño de casilla`, la misma fórmula que muestra el modo depuración como Col/Row.
- La primera posición solo se recuerda: empezar a caminar no da puntos por la casilla inicial.
- Caminar de ida y vuelta entre dos casillas también suma. Es una simplificación aceptada para la demostración.
