package ar.edu.anden.domain.repository

import ar.edu.anden.domain.model.Robot

interface FleetRepository {
    fun local(): List<Robot>
    suspend fun refresh(): List<Robot>
    fun reviewedIds(): Set<String>
    fun markReviewed(id: String)
    fun close()
}
