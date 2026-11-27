package ar.edu.anden.domain.model

class InvalidRoundException(val robotId: String, val battery: Int) :
    Exception("Batería fuera de rango en $robotId: $battery")
