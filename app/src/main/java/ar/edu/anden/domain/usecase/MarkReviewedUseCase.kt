package ar.edu.anden.domain.usecase

import ar.edu.anden.domain.repository.FleetRepository

class MarkReviewedUseCase(private val repository: FleetRepository) {
    operator fun invoke(id: String) = repository.markReviewed(id)
}
