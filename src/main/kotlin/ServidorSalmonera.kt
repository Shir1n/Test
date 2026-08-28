package org.example

object ServidorSalmonera {
    fun consultarProduccion(centroCultivo: CentroCultivo): Double {
        return centroCultivo.produccionToneladas
    }
}