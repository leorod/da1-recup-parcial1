package ar.edu.anden.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import ar.edu.anden.data.repository.FleetRepositoryImpl
import ar.edu.anden.domain.model.InvalidRoundException
import ar.edu.anden.domain.model.Robot
import ar.edu.anden.domain.repository.FleetRepository
import ar.edu.anden.domain.usecase.GetLocalFleetUseCase
import ar.edu.anden.domain.usecase.GetReviewedIdsUseCase
import ar.edu.anden.domain.usecase.MarkReviewedUseCase
import ar.edu.anden.domain.usecase.RefreshFleetUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PanelModel(app: Application) : AndroidViewModel(app) {
    private val repo: FleetRepository = FleetRepositoryImpl(app)
    private val getLocalFleet = GetLocalFleetUseCase(repo)
    private val refreshFleet = RefreshFleetUseCase(repo)
    private val getReviewedIds = GetReviewedIdsUseCase(repo)
    private val markReviewedUseCase = MarkReviewedUseCase(repo)
    private val current = MutableStateFlow(PanelState())
    val state = current.asStateFlow()

    init {
        load(false)
        loadReviewed()
    }

    private fun loadReviewed() {
        viewModelScope.launch {
            try {
                val ids = withContext(Dispatchers.IO) { getReviewedIds() }
                current.update { it.copy(reviewedIds = it.reviewedIds + ids) }
            } catch (cancel: CancellationException) {
                throw cancel
            } catch (error: Exception) {
                current.update { it.copy(status = "No se pudieron leer las revisiones.") }
            }
        }
    }

    fun markReviewed(id: String) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) { markReviewedUseCase(id) }
                current.update { it.copy(reviewedIds = it.reviewedIds + id) }
            } catch (cancel: CancellationException) {
                throw cancel
            } catch (error: Exception) {
                current.update { it.copy(status = "No se pudo guardar la revisión. Podés reintentar.") }
            }
        }
    }

    fun inspect(robot: Robot) = current.update { it.copy(selectedId = robot.id) }

    fun setLowBatteryOnly(enabled: Boolean) = current.update { it.copy(lowBatteryOnly = enabled) }

    fun load(remote: Boolean) {
        if (current.value.busy) return
        current.update { it.copy(busy = true) }
        viewModelScope.launch {
            try {
                val rows = withContext(Dispatchers.IO) { if (remote) refreshFleet() else getLocalFleet() }
                current.update { state ->
                    state.copy(
                        rows = rows,
                        selectedId = state.selectedId?.takeIf { id -> rows.any { it.id == id } },
                        status = if (remote) "Actualización recibida" else "Copia local"
                    )
                }
            } catch (cancel: CancellationException) {
                throw cancel
            } catch (invalid: InvalidRoundException) {
                current.update {
                    it.copy(
                        status = "Ronda rechazada: la batería de ${invalid.robotId} es ${invalid.battery}% " +
                            "(debe estar entre 0 y 100). Se conserva la última copia válida."
                    )
                }
            } catch (error: Exception) {
                current.update { it.copy(status = "Lectura fallida. Podés reintentar.") }
            } finally {
                current.update { it.copy(busy = false) }
            }
        }
    }
    override fun onCleared() { repo.close() }
}
