package com.example.intro93

/**
 * Project: Intro93
 * From: com.example.intro93
 * Created by: lizjaimes
 * On: 23/06/2026
 * All rights reserved: 2026
 */


fun main() {

    val participantes = mutableMapOf<String, Int>()

    val categorias = arrayOf(
        "Leyenda",
        "Experto",
        "Competidor",
        "Novato")

    while (true) {
        mostrarMenu()

        val opcion = readln().toIntOrNull() ?: 0

        when (opcion) {
            1 -> {
            println("Ingrese el nombre del participante:")
            val nombre = readln().trim()

            // aquí se valida  que solo contenga letras y espacios
            val soloLetras = nombre.all { it.isLetter() || it.isWhitespace() }

            if (nombre.isBlank()) {
                println("Error: El nombre no puede estar vacío.")
            } else if (!soloLetras) {
                println("Error: El nombre debe contener únicamente letras.")
            } else if (participantes.containsKey(nombre)) {
                println("Error: El participante ya está registrado.")
            } else {
                //cualquier participante inicia con 0 puntos
                participantes[nombre] = 0
                println("Participante registrado con éxito.")
            }
        }

            2 -> {
                if (participantes.isEmpty()) {
                    println("No hay participantes registrados.")
                    continue
                }

                println("Ingrese el nombre del participante:")
                val nombre = readln().trim()

                if (!participantes.containsKey(nombre)) {
                    println("Error: El participante no existe.")
                    continue
                }

                println("Ingrese los puntos a registrar:")
                val puntosNuevos = readln().toIntOrNull() ?: 0

                if (puntosNuevos <= 0) {
                    println("Error: Los puntos deben ser mayores que cero.")
                } else {
                    // aquí se suman los puntos nuevos que se ingresan con los que ya tenía acumulados
                    val puntosActuales = participantes[nombre] ?: 0
                    participantes[nombre] = puntosActuales + puntosNuevos
                    println("Puntos registrados correctamente.")
                }
            }

            3 -> {
                println("Ingrese el nombre del participante a consultar:")
                val nombre = readln().trim()

                if (!participantes.containsKey(nombre)) {
                    println("Error: Participante no encontrado.")
                    continue
                }

                val totalPuntos = participantes[nombre] ?: 0
                // Usamos la función con la que se cálcula la categoría
                val categoria = obtenerCategoria(totalPuntos)

                println("\n===== INFORMACIÓN DEL PARTICIPANTE =====")
                println("Nombre: $nombre")
                println("Total de puntos acumulados: $totalPuntos")
                println("Categoría obtenida: $categoria")
            }

            4 -> {
                if (participantes.isEmpty()) {
                    println("No hay participantes registrados en el torneo.")
                    continue
                }
                mostrarEstadisticas(participantes, categorias)
            }

            5 -> {
                println("¿Está seguro de finalizar el programa? (S/N)")
                val respuesta = readln().trim()
                if (respuesta.uppercase() == "S") {
                    println("Sistema cerrado. Nos vemos prontov")
                    return
                }
            }

            else -> {
                println("Opción inválida. Intente de nuevo.")
            }
        }
    }
}

fun mostrarMenu() {
    println(
        """
        
        ===== SISTEMA DE TORNEO DE VIDEOJUEGOS =====
        1. Registrar participante
        2. Registrar puntos
        3. Consultar participante
        4. Mostrar estadísticas del torneo
        5. Salir
        
        Seleccione una opción:
        """.trimIndent()
    )
}

fun mostrarEstadisticas(participantes: MutableMap<String, Int>, categorias: Array<String>) {
    var totalPuntosTorneo = 0
    var maxPuntos = Int.MIN_VALUE
    var minPuntos = Int.MAX_VALUE
    var jugadorGanando = ""
    var jugadorPerdiendo = ""

    var contadorLeyenda = 0
    var contadorExperto = 0
    var contadorCompetidor = 0
    var contadorNovato = 0

    for ((nombre, puntos) in participantes) {
        totalPuntosTorneo += puntos

        if (puntos > maxPuntos) {
            maxPuntos = puntos
            jugadorGanando = nombre
        }

        if (puntos < minPuntos) {
            minPuntos = puntos
            jugadorPerdiendo = nombre
        }

        when (obtenerCategoria(puntos)) {
            "Leyenda" -> contadorLeyenda++
            "Experto" -> contadorExperto++
            "Competidor" -> contadorCompetidor++
            "Novato" -> contadorNovato++
        }
    }

    val promedio = totalPuntosTorneo.toDouble() / participantes.size

    println("\n===== ESTADÍSTICAS DEL TORNEO =====")
    println("Cantidad total de participantes: ${participantes.size}")
    println("Total de puntos acumulados: $totalPuntosTorneo")
    println("Promedio de puntos por participante: $promedio")
    println("Participante con mayor cantidad de puntos: $jugadorGanando ($maxPuntos pts)")
    println("Participante con menor cantidad de puntos: $jugadorPerdiendo ($minPuntos pts)")

    println("\n===== CANTIDAD POR CATEGORÍAS =====")
    println("${categorias[0]}: $contadorLeyenda")
    println("${categorias[1]}: $contadorExperto")
    println("${categorias[2]}: $contadorCompetidor")
    println("${categorias[3]}: $contadorNovato")
}

// ESTA FUNCIÓN RETORNA EL VALOR ESTADÍSTICO DEL JUGADOR
fun obtenerCategoria(puntos: Int): String {
    return when {
        puntos >= 1000 -> "Leyenda"
        puntos >= 500 -> "Experto"
        puntos >= 200 -> "Competidor"
        else -> "Novato"
    }
}