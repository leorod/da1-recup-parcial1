package ar.edu.anden.domain.model

val BATTERY_RANGE = 0..100

/** Rechaza la ronda completa si alguna batería está fuera de [BATTERY_RANGE]. Una ronda vacía es válida. */
fun validateRound(rows: List<Robot>) {
    rows.firstOrNull { it.battery !in BATTERY_RANGE }?.let { throw InvalidRoundException(it.id, it.battery) }
}
