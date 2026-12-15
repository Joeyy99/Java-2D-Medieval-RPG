# Pantalla del ranking (parte 3)

![Pantalla del ranking al morir](images/leaderboard.png)

*(Imagen generada ejecutando el juego real sin ventana. El tiempo de la partida sale 0:00 porque la simulación fue instantánea.)*

## Qué ocurre
1. El jugador muere y se reproduce la animación normal.
2. Al terminar la animación, la partida se **guarda en el ranking** y aparece la tabla (antes de *Game Over*).
3. **Enter** o **Espacio** cierra la tabla y muestra el menú habitual de *Game Over* (Retry / Quit).

## Teclas (solo mientras se ve la tabla)
| Tecla | Acción |
|---|---|
| **T** | Cambia el algoritmo de ordenamiento (Bubble → Selection → Insertion → Shell → Merge → Quick) y vuelve a ordenar |
| **Enter** / **Espacio** | Continuar al menú de *Game Over* |

## Qué muestra
- Las 10 primeras posiciones (nivel, enemigos, tiempo y puntaje). La partida actual está **resaltada**; si queda fuera del top 10, se muestra debajo.
- `Your rank: #9 of 11`: posición encontrada con búsqueda binaria.
- `Binary Search: 2 cmp    Linear Search: 9 cmp`: comparaciones de cada búsqueda.
- `Sort: 27 cmp, 0 swp, 78 mov`: operaciones del ordenamiento elegido (con la misma definición de `docs/metrics-definitions.md`).

## Cambios en archivos originales
| Archivo | Cambio | Motivo |
|---|---|---|
| `main/GameManager.java` | Campo `leaderboard` | Compartir el ranking entre la pantalla, el teclado y la muerte |
| `main/tools/ui/UI.java` | En `drawDyingState`: guardar la partida al terminar la animación. En `drawGameOverScreen`: dibujar la tabla si está visible | Ahí ocurre ya la transición a *Game Over* |
| `main/tools/KeyHandler.java` | En `gameOverState`: mientras la tabla está visible solo funcionan T y Enter/Espacio | Es donde ya se gestionan las teclas de esa pantalla |

## Demostración rápida (1 minuto)
1. Jugar unos segundos, matar a un enemigo, dejar que otro te derrote.
2. En la tabla, señalar la fila resaltada y el `Your rank`.
3. Pulsar **T** varias veces: cambia el algoritmo y las operaciones, pero **el orden final es el mismo**.
4. Comparar `Binary Search` frente a `Linear Search`.
5. **Enter** y elegir *Retry*: la partida nueva empieza con el contador en cero.
