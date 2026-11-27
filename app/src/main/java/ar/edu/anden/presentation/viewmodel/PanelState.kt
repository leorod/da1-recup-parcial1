package ar.edu.anden.presentation.viewmodel

import ar.edu.anden.domain.model.Robot

data class PanelState(
    val rows: List<Robot> = emptyList(),
    val detail: Robot? = null,
    val busy: Boolean = false,
    val status: String = ""
)
