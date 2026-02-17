package com.example.moldriskapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.moldriskapp.data.QuestionnaireData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class QuestionnaireViewModel : ViewModel() {
    private val _data = MutableStateFlow(QuestionnaireData())
    val data: StateFlow<QuestionnaireData> = _data.asStateFlow()

    fun updateAmbiente(
        humedadVisible: Int,
        mohoVisible: Int,
        olorHumedad: Int,
        ventilacion: Int
    ) {
        _data.value = _data.value.copy(
            humedadVisible = humedadVisible,
            mohoVisible = mohoVisible,
            olorHumedad = olorHumedad,
            ventilacion = ventilacion
        )
    }

    fun updateExposicion(
        horasDiarias: Int,
        frecuenciaSemanal: Int,
        poblacionVulnerable: Int
    ) {
        _data.value = _data.value.copy(
            horasDiarias = horasDiarias,
            frecuenciaSemanal = frecuenciaSemanal,
            poblacionVulnerable = poblacionVulnerable
        )
    }

    fun updateSintomas(
        irritacionOcular: Boolean,
        congestionNasal: Boolean,
        tosPersistente: Boolean,
        fatiga: Boolean,
        dificultadRespiratoria: Boolean
    ) {
        _data.value = _data.value.copy(
            irritacionOcular = irritacionOcular,
            congestionNasal = congestionNasal,
            tosPersistente = tosPersistente,
            fatiga = fatiga,
            dificultadRespiratoria = dificultadRespiratoria
        )
    }

    fun reset() {
        _data.value = QuestionnaireData()
    }
}