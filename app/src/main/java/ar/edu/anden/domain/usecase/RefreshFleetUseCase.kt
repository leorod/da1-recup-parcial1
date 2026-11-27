package ar.edu.anden.domain.usecase

import ar.edu.anden.domain.model.Robot
import ar.edu.anden.domain.repository.FleetRepository

class RefreshFleetUseCase(private val repository: FleetRepository) {
    suspend operator fun invoke(): List<Robot> = repository.refresh()
}
