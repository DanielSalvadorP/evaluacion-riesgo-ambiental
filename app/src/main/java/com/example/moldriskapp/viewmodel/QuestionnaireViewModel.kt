package com.example.moldriskapp.viewmodel
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.moldriskapp.data.QuestionnaireData
import com.example.moldriskapp.data.database.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class QuestionnaireViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: EvaluationRepository

    init {
        val dao = AppDatabase.getDatabase(application).evaluationDao()
        repository = EvaluationRepository(dao)
    }

    private val _data = MutableStateFlow(QuestionnaireData())
    val data: StateFlow<QuestionnaireData> = _data.asStateFlow()

    // Historial
    val allEvaluations: StateFlow<List<EvaluationEntity>> = repository.allEvaluations
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val evaluationCount: StateFlow<Int> = repository.evaluationCount
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val averageScore: StateFlow<Double?> = repository.averageScore
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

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

    fun saveEvaluation() {
        viewModelScope.launch {
            val entity = EvaluationEntity.fromQuestionnaireData(_data.value)
            repository.insert(entity)
        }
    }

    fun deleteEvaluation(evaluation: EvaluationEntity) {
        viewModelScope.launch {
            repository.delete(evaluation)
        }
    }

    fun deleteAllEvaluations() {
        viewModelScope.launch {
            repository.deleteAll()
        }
    }

    fun reset() {
        _data.value = QuestionnaireData()
    }
}