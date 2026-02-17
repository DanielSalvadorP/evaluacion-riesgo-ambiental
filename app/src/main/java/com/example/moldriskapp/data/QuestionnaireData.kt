package com.example.moldriskapp.data

data class QuestionnaireData(
    // Ambiente (40%)
    var humedadVisible: Int = 0,        // 0-3
    var mohoVisible: Int = 0,           // 0-4
    var olorHumedad: Int = 0,           // 0-3
    var ventilacion: Int = 0,           // 0-3

    // Exposición (30%)
    var horasDiarias: Int = 0,          // 0-3
    var frecuenciaSemanal: Int = 0,     // 0-3
    var poblacionVulnerable: Int = 0,   // 0-3

    // Síntomas (30%)
    var irritacionOcular: Boolean = false,
    var congestionNasal: Boolean = false,
    var tosPersistente: Boolean = false,
    var fatiga: Boolean = false,
    var dificultadRespiratoria: Boolean = false
) {
    fun calcularScore(): ResultadoScore {
        // Bloque Ambiente (max 13)
        val ambienteRaw = humedadVisible + mohoVisible + olorHumedad + ventilacion
        val ambienteScore = (ambienteRaw / 13.0) * 40

        // Bloque Exposición (max 9)
        val exposicionRaw = horasDiarias + frecuenciaSemanal + poblacionVulnerable
        val exposicionScore = (exposicionRaw / 9.0) * 30

        // Bloque Síntomas (max 5, multiplicado x2 = 10)
        val sintomasRaw = listOf(
            irritacionOcular,
            congestionNasal,
            tosPersistente,
            fatiga,
            dificultadRespiratoria
        ).count { it }
        val sintomasScore = (sintomasRaw * 2 / 10.0) * 30

        // Score total
        val totalScore = ambienteScore + exposicionScore + sintomasScore

        // Clasificación
        val nivel = when {
            totalScore < 25 -> NivelRiesgo.BAJO
            totalScore < 50 -> NivelRiesgo.MODERADO
            totalScore < 75 -> NivelRiesgo.ALTO
            else -> NivelRiesgo.CRITICO
        }

        return ResultadoScore(
            ambienteScore = ambienteScore,
            exposicionScore = exposicionScore,
            sintomasScore = sintomasScore,
            totalScore = totalScore,
            nivel = nivel
        )
    }
}

data class ResultadoScore(
    val ambienteScore: Double,
    val exposicionScore: Double,
    val sintomasScore: Double,
    val totalScore: Double,
    val nivel: NivelRiesgo
)

enum class NivelRiesgo(val displayName: String, val color: androidx.compose.ui.graphics.Color) {
    BAJO("Bajo", androidx.compose.ui.graphics.Color(0xFF4CAF50)),
    MODERADO("Moderado", androidx.compose.ui.graphics.Color(0xFFFFC107)),
    ALTO("Alto", androidx.compose.ui.graphics.Color(0xFFFF9800)),
    CRITICO("Crítico", androidx.compose.ui.graphics.Color(0xFFF44336))
}
