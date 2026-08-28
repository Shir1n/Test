package org.example

class GestorCentros {
    private val lista = mutableListOf<CentroCultivo>()

    fun agregar(centroCultivo: CentroCultivo){
        lista.add(centroCultivo)
    }
    fun listar(): List<CentroCultivo>{
        return lista
    }
    fun buscarPorId(id: Int): CentroCultivo? {
        return lista.find { it.id == id}
    }
}