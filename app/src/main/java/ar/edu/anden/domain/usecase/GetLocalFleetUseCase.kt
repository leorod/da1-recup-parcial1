package ar.edu.anden.domain.usecase

import ar.edu.anden.domain.model.Robot
import ar.edu.anden.domain.repository.FleetRepository

class GetLocalFleetUseCase(private val repository: FleetRepository) {
    operator fun invoke(): List<Robot> = repository.local()
}
