package ar.edu.anden.domain.model

const val LOW_BATTERY_THRESHOLD = 30

data class Robot(val id: String, val sector: String, val battery: Int) {
    val isLowBattery: Boolean get() = battery < LOW_BATTERY_THRESHOLD
}
