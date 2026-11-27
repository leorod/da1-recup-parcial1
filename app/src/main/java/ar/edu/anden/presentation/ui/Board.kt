package ar.edu.anden.presentation.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ar.edu.anden.domain.model.Robot
import ar.edu.anden.presentation.viewmodel.PanelState

@Composable
fun Board(
    state: PanelState,
    refresh: () -> Unit,
    inspect: (Robot) -> Unit,
    setLowBatteryOnly: (Boolean) -> Unit,
    markReviewed: (String) -> Unit
) {
    MaterialTheme {
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                Button(onClick = refresh, enabled = !state.busy) { Text("Actualizar flota") }
                Text(if (state.busy) "Leyendo…" else state.status)
            }
            state.detail?.let { robot ->
                item {
                    Card(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(12.dp)) {
                            Text("Ficha · ${robot.id}", style = MaterialTheme.typography.titleLarge)
                            Text("${robot.sector} · Batería ${robot.battery}%")
                            if (robot.id in state.reviewedIds) {
                                Text("Revisada ✔", style = MaterialTheme.typography.titleMedium)
                            } else {
                                Button(onClick = { markReviewed(robot.id) }) { Text("Marcar como revisada") }
                            }
                        }
                    }
                }
            }
            item {
                FilterChip(
                    selected = state.lowBatteryOnly,
                    onClick = { setLowBatteryOnly(!state.lowBatteryOnly) },
                    label = { Text("Solo batería baja") }
                )
            }
            item { Text("Unidades (${state.visibleRows.size})", style = MaterialTheme.typography.titleMedium) }
            items(state.visibleRows, key = { it.id }) { robot ->
                OutlinedButton(onClick = { inspect(robot) }, modifier = Modifier.fillMaxWidth()) {
                    Text("${robot.id} · ${robot.sector} · ${robot.battery}%")
                }
            }
        }
    }
}
