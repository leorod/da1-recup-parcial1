package ar.edu.anden.domain.usecase

import ar.edu.anden.domain.repository.FleetRepository

class GetReviewedIdsUseCase(private val repository: FleetRepository) {
    operator fun invoke(): Set<String> = repository.reviewedIds()
}
