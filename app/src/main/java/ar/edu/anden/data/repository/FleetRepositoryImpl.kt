package ar.edu.anden.data.repository

import android.content.Context
import ar.edu.anden.data.local.FleetStore
import ar.edu.anden.data.remote.FleetApi
import ar.edu.anden.domain.model.Robot
import ar.edu.anden.domain.model.validateRound
import ar.edu.anden.domain.repository.FleetRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class FleetRepositoryImpl(context: Context) : FleetRepository {
    private val store = FleetStore(context)
    private val api = Retrofit.Builder().baseUrl("http://localhost:8765/")
        .addConverterFactory(GsonConverterFactory.create()).build().create(FleetApi::class.java)

    override fun local(): List<Robot> = store.read()
    override suspend fun refresh(): List<Robot> {
        val round = api.read()
        validateRound(round)
        store.replace(round)
        return local()
    }
    override fun reviewedIds(): Set<String> = store.readReviewedIds()
    override fun markReviewed(id: String) = store.markReviewed(id)
    override fun close() = store.close()
}
