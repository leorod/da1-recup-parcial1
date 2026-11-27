# Notas de implementación y diseño

- Refactor del código respetando Clean Architecture para MVVM:
  - Se descompuso Fleet.kt en archivos separados para cada clase y se crearon paquetes para las 3 capas:
    - `data`
      - Subpaquetes `local`, `remote`, `repository`, conteniendo FleetStore, FleetApi y FleetRepositoryImpl respectivamente. FleetRepositoryImpl parte de la preexistente FleetRepository, que fue separada en API (ahora en `domain`) e Implementación
    - `domain`:
      - `model`, con la data class Robot
      - `repository`, con la interfaz de FleetRepository
      - `usecase`, contiene los nuevos UseCases creados para GetLocalFleet, que consumen `local()` y `refresh()` respectivamente del FleetRepository
    - `presentation`:
      - `viewmodel` contiene PanelModel y PanelState (antes todo junto en PanelModel)
      - `ui` con el activity y el composable Board 

# Consigna 1

- Filtro agregado en memoria en el state del Composable. La llamada al Repository siempre trae todos los robots, el filtro se hace localmente e independientemente del estado de red. Considero que no tendría sentido agregar el filtro en la llamada remota en este caso debido al volumen de los datos, la cantidad de robots siempre va a ser acotada, si se tratara de otro modelo de datos más grande como un catalogo de productos sí correspondería aplicar una estrategia distinta.

# Consigna 2

- PanelState ahora en vez de guardar el objeto entero del Robot seleccionado, guarda una referencia al ID del robot, y para ver el detalle se busca el robot correspondiente en la lista disponible, de forma tal que si el robot seleccionado no está en la ronda actual, no se muestre más.

# Consigna 3

- Se persiste la revisión en una tabla SQLite aparte (reviewed, con el ID del Robot como primary key e INSERT OR IGNORE para que marcar dos veces sea idempotente), separada de fleet porque esta se reemplaza completa en cada actualización y borraría la marca. PanelState mantiene el set reviewedIds, cargado al iniciar y actualizado tras escribir en disco.

# Consigna 4

- Agregado `data/FleetRound.kt` con la función validateRound para validar las rondas, si algún robot tiene un valor fuera del rango válido de batería se lanza `InvalidRoundException` que es catcheada en el ViewModel para mostrar el error en el texto de status.