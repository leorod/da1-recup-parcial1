package ar.edu.anden.presentation.viewmodel

import ar.edu.anden.domain.model.Robot

data class PanelState(
    val rows: List<Robot> = emptyList(),
    val selectedId: String? = null,
    val busy: Boolean = false,
    val status: String = "",
    val lowBatteryOnly: Boolean = false,
    val reviewedIds: Set<String> = emptySet()
) {
    val detail: Robot?
        get() = selectedId?.let { id -> rows.firstOrNull { it.id == id } }

    val visibleRows: List<Robot>
        get() = if (lowBatteryOnly) rows.filter { it.isLowBattery } else rows
}
