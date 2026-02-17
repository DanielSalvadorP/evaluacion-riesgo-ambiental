package com.example.moldriskapp.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.moldriskapp.data.QuestionnaireData
import java.util.Date

@Entity(tableName = "evaluations")
data class EvaluationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val fecha: Long = System.currentTimeMillis(),

    // Ambiente
    val humedadVisible: Int,
    val mohoVisible: Int,
    val olorHumedad: Int,
    val ventilacion: Int,

    // Exposición
    val horasDiarias: Int,
    val frecuenciaSemanal: Int,
    val poblacionVulnerable: Int,

    // Síntomas
    val irritacionOcular: Boolean,
    val congestionNasal: Boolean,
    val tosPersistente: Boolean,
    val fatiga: Boolean,
    val dificultadRespiratoria: Boolean,

    // Resultados calculados
    val ambienteScore: Double,
    val exposicionScore: Double,
    val sintomasScore: Double,
    val totalScore: Double,
    val nivelRiesgo: String // "BAJO", "MODERADO", "ALTO", "CRITICO"
) {
    fun toQuestionnaireData(): QuestionnaireData {
        return QuestionnaireData(
            humedadVisible = humedadVisible,
            mohoVisible = mohoVisible,
            olorHumedad = olorHumedad,
            ventilacion = ventilacion,
            horasDiarias = horasDiarias,
            frecuenciaSemanal = frecuenciaSemanal,
            poblacionVulnerable = poblacionVulnerable,
            irritacionOcular = irritacionOcular,
            congestionNasal = congestionNasal,
            tosPersistente = tosPersistente,
            fatiga = fatiga,
            dificultadRespiratoria = dificultadRespiratoria
        )
    }

    companion object {
        fun fromQuestionnaireData(data: QuestionnaireData): EvaluationEntity {
            val resultado = data.calcularScore()
            return EvaluationEntity(
                humedadVisible = data.humedadVisible,
                mohoVisible = data.mohoVisible,
                olorHumedad = data.olorHumedad,
                ventilacion = data.ventilacion,
                horasDiarias = data.horasDiarias,
                frecuenciaSemanal = data.frecuenciaSemanal,
                poblacionVulnerable = data.poblacionVulnerable,
                irritacionOcular = data.irritacionOcular,
                congestionNasal = data.congestionNasal,
                tosPersistente = data.tosPersistente,
                fatiga = data.fatiga,
                dificultadRespiratoria = data.dificultadRespiratoria,
                ambienteScore = resultado.ambienteScore,
                exposicionScore = resultado.exposicionScore,
                sintomasScore = resultado.sintomasScore,
                totalScore = resultado.totalScore,
                nivelRiesgo = resultado.nivel.name
            )
        }
    }
}