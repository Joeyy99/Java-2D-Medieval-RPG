# Integración de los algoritmos con el inventario del juego

Los algoritmos del proyecto se usan dentro de Tiny Adventure, en la pantalla de inventario (tecla **E**),
sin cambiar las reglas ni la arquitectura del juego.

![Pantalla de inventario con el cuadro de herramientas](images/inventory-tools.png)

*(Imagen generada ejecutando el juego real sin ventana: inventario ordenado por nombre y búsqueda de la llave.)*

## Teclas nuevas (solo en la pantalla de inventario)
| Tecla | Acción | Algoritmo que interviene |
|---|---|---|
| **N** | Ordena el inventario por **nombre** | El algoritmo de ordenamiento seleccionado |
| **V** | Ordena por **valor** (precio) | El seleccionado |
| **C** | Ordena por **cantidad** (amount) | El seleccionado |
| **T** | Cambia el algoritmo: Bubble → Selection → Insertion → Shell → Merge → Quick → Bubble… | — |
| **F** | **Busca la llave** ("Key") y mueve el cursor a su casilla | Búsqueda **binaria** si el inventario está ordenado por nombre; si no, búsqueda **lineal** |
| **B** | **Compara los 6 algoritmos** con los mismos datos y muestra una tabla en la consola | Los 6 |

Después de cada acción, el cuadro de abajo a la derecha muestra el resultado, por ejemplo
`Name: 7 cmp, 0 swp, 5 mov` (comparaciones, intercambios y movimientos, con las mismas definiciones
de `docs/metrics-definitions.md`) o `Key at slot 1 (Binary, 2 cmp)`.

## Archivos nuevos
| Archivo | Responsabilidad |
|---|---|
| `inventory/InventorySortKey` | Enum con los criterios: `NAME`, `PRICE`, `AMOUNT` |
| `inventory/InventoryComparators` | Comparadores por criterio. En precio y cantidad, el empate se resuelve por nombre para que **todos los algoritmos den el mismo orden final**, incluso los no estables |
| `inventory/InventoryOrganizer` | Conecta el inventario con los algoritmos: ordenar, buscar, comparar y recordar el algoritmo elegido |
| `InventoryOrganizerTest`, `InventoryComparatorsTest` | 13 pruebas unitarias (no necesitan abrir el juego) |

## Archivos originales modificados (y por qué)
| Archivo | Cambio | Motivo |
|---|---|---|
| `main/tools/KeyHandler.java` | Un campo (`inventoryOrganizer`), una llamada en `characterState` y el método `inventoryTools` con las teclas | Es donde ya se gestionan las teclas de cada estado del juego. No se tocan las teclas existentes (W/A/S/D, Enter, E, Esc) |
| `main/tools/ui/UI.java` | Un `import`, una llamada y el método `drawInventoryTools()` | Dibuja el cuadro con las teclas y el resultado. Está en la zona libre del lado derecho de la pantalla de inventario; no se mueve nada existente |
| `entity/player/Player.java` | `searchItemInventory` ahora usa nuestra `LinearSearch` en vez de su propio `for` | Aplicación real de la búsqueda lineal. **Mismo comportamiento**: primera coincidencia por nombre exacto y devuelve `999` si no existe (lo usan `canObtainItem` y `NpcRock`) |

No se modificaron `GameManager`, `SaveLoad`, `Entity` ni `PathFinder`.

## Por qué es seguro
- Ordenar solo cambia el **orden** de los mismos objetos en la lista; no crea ni destruye ítems.
- El arma y el escudo equipados se guardan como referencias a objetos (`currentWeapon`, `currentShield`), no como posiciones,
  así que siguen equipados. `SaveLoad` calcula sus posiciones en el momento de guardar.
- Los comparadores usan el campo `name`, que es el identificador de cada ítem en el juego.

## Cómo demostrarlo ante el profesor
1. Abrir el inventario (**E**), pulsar **N**: queda ordenado alfabéticamente. Mostrar el cuadro con comparaciones y movimientos.
2. Pulsar **T** varias veces y **N**/**V**/**C**: mismo resultado final con distintos algoritmos, distinto número de operaciones.
3. Pulsar **F**: con el inventario ordenado por nombre dice `Binary`; si se desordena (por ejemplo con **V**) dice `Linear`.
   Explicar por qué la binaria exige datos ordenados.
4. Pulsar **B** y mostrar la tabla de la consola: con tan pocos ítems las diferencias son pequeñas; por eso existe el
   benchmark independiente (10 a 10 000 elementos) que muestra el crecimiento real.
5. Mencionar que el A* de `PathFinder` se analiza en `docs/astar-analysis.md` y se puede ver en vivo con **F9**.

## Qué se verificó y qué falta probar a mano
Verificado: compilación de todo el proyecto, 118 pruebas unitarias, y una ejecución del juego real **sin ventana** que abre el inventario,
pulsa N, F, T, V y B, y comprueba que `searchItemInventory("Key")` devuelve 2 y un ítem inexistente devuelve 999 (igual que antes).

**Falta probar jugando** (checklist):
- [ ] Abrir el inventario con **E**: se ven el inventario, la descripción y el cuadro nuevo sin superposiciones.
- [ ] Ordenar (N, V, C) y equipar un arma o escudo: sigue equipado y las estadísticas (Attack/Defense) no cambian.
- [ ] Recoger un objeto nuevo, abrir el inventario y ordenar otra vez.
- [ ] Guardar la partida y cargarla: el orden del inventario se conserva y el arma/escudo siguen equipados.
- [ ] Abrir una puerta con la llave (usa `searchItemInventory`).
- [ ] Comprar y vender con un vendedor: sin cambios.
