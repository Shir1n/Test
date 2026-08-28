package org.example

data class CentroCultivo(
    val id: Int,
    val nombre: String,
    val ubicacion: String,
    val produccionToneladas: Double,
    var encargado: String?
)
