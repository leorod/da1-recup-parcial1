package ar.edu.anden.data.remote

import ar.edu.anden.domain.model.Robot
import retrofit2.http.GET

interface FleetApi {
    @GET("fleet") suspend fun read(): List<Robot>
}
