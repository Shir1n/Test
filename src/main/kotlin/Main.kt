package org.example

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    val gestor = GestorCentros()

    var opcion: Int

    do {
        println()
        println("===== MENÚ PRINCIPAL =====")
        println("1. Registrar centro")
        println("2. Listar centros")
        println("3. Buscar centro por ID")
        println("4. Consultar producción en servidor")
        println("5. Salir")
        print("Seleccione una opción: ")

        opcion = readln().toInt()

        when (opcion) {
            1 -> {
                    print("Ingrese el ID: ")
                    val id = readln().toInt()

                    print("Ingrese el nombre: ")
                    val nombre = readln()

                    print("Ingrese la ubicación: ")
                    val ubicacion = readln()

                    print("Ingrese la producción en toneladas: ")
                    val produccionToneladas = readln().toDouble()

                    print("Ingrese el encargado: ")
                    val encargado = readln()

                    val centro = CentroCultivo(
                        id,
                        nombre,
                        ubicacion,
                        produccionToneladas,
                        encargado
                    )

                    gestor.agregar(centro)

                    println("Centro registrado correctamente.")
                }

            2 -> {
                println("lista de Centros: ")
                    val centros = gestor.listar()

                    for (centro in centros) {
                        println(centro)
                    }


            }

            3 -> {
                print("Ingrese el ID del centro: ")
                val id = readln().toInt()

                val centro = gestor.buscarPorId(id)

                if (centro != null) {
                    println("Centro encontrado:")
                    println(centro)
                } else {
                    println("No se encontró ningún centro con el ID $id")
                }
            }


            4 -> {
                print("Ingrese el ID del centro: ")
                val id = readln().toInt()

                val centro = gestor.buscarPorId(id)

                if (centro != null) {
                    val produccion = ServidorSalmonera.consultarProduccion(centro)

                    println("Centro: ${centro.nombre}")
                    println("Producción: $produccion toneladas")
                } else {
                    println("No se encontró ningún centro con el ID $id")
                }
            }


            5 -> {
                println("Saliendo del programa...")
            }

            else -> {
                println("Opción no válida. Intente nuevamente.")
            }
        }

    } while (opcion != 5)
}
