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