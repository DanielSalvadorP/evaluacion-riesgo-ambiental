package com.example.moldriskapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.*
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.moldriskapp.data.NivelRiesgo
import com.example.moldriskapp.ui.navigation.*
import com.example.moldriskapp.viewmodel.QuestionnaireViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun DetalleScreen(
    navController: NavController,
    evaluationId: Long,
    viewModel: QuestionnaireViewModel
) {
    val allEvaluations by viewModel.allEvaluations.collectAsState()
    val evaluation = allEvaluations.find { it.id == evaluationId }
    val dateFormat = remember { SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()) }

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Detalle de Evaluación") },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                }
            }
        )

        if (evaluation == null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Evaluación no encontrada", fontSize = 18.sp, color = Color.Gray)
            }
        } else {
            val nivel = NivelRiesgo.valueOf(evaluation.nivelRiesgo)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // Fecha
                Text(
                    text = dateFormat.format(Date(evaluation.fecha)),
                    fontSize = 14.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Resultado principal
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = nivel.color.copy(alpha = 0.2f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Nivel de Riesgo", fontSize = 16.sp, color = Color.Gray)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = nivel.displayName,
                            fontSize = 36.sp,
                            fontWeight = FontWeight.Bold,
                            color = nivel.color
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "${evaluation.totalScore.toInt()} / 100",
                            fontSize = 48.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Dimensiones
                Text("Desglose", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))

                DimensionCard(
                    titulo = "Ambiente",
                    puntos = evaluation.ambienteScore.toInt(),
                    maxPuntos = 40,
                    color = Color(0xFF2196F3)
                )
                Spacer(modifier = Modifier.height(12.dp))

                DimensionCard(
                    titulo = "Exposición",
                    puntos = evaluation.exposicionScore.toInt(),
                    maxPuntos = 30,
                    color = Color(0xFFFF9800)
                )
                Spacer(modifier = Modifier.height(12.dp))

                DimensionCard(
                    titulo = "Síntomas",
                    puntos = evaluation.sintomasScore.toInt(),
                    maxPuntos = 30,
                    color = Color(0xFFF44336)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Respuestas detalladas
                Text("Respuestas Detalladas", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))

                DetailSection(
                    title = "Ambiente",
                    items = listOf(
                        "Humedad visible" to getHumedadText(evaluation.humedadVisible),
                        "Moho visible" to getMohoText(evaluation.mohoVisible),
                        "Olor a humedad" to getOlorText(evaluation.olorHumedad),
                        "Ventilación" to getVentilacionText(evaluation.ventilacion)
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                DetailSection(
                    title = "Exposición",
                    items = listOf(
                        "Horas diarias" to getHorasText(evaluation.horasDiarias),
                        "Frecuencia semanal" to getFrecuenciaText(evaluation.frecuenciaSemanal),
                        "Población vulnerable" to getPoblacionText(evaluation.poblacionVulnerable)
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                DetailSection(
                    title = "Síntomas",
                    items = buildList {
                        if (evaluation.irritacionOcular) add("Irritación ocular" to "Sí")
                        if (evaluation.congestionNasal) add("Congestión nasal" to "Sí")
                        if (evaluation.tosPersistente) add("Tos persistente" to "Sí")
                        if (evaluation.fatiga) add("Fatiga" to "Sí")
                        if (evaluation.dificultadRespiratoria) add("Dificultad respiratoria" to "Sí")
                        if (isEmpty()) add("Sin síntomas" to "")
                    }
                )
            }
        }
    }
}

@Composable
fun DetailSection(
    title: String,
    items: List<Pair<String, String>>
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            items.forEach { (label, value) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(label, fontSize = 14.sp, color = Color.Gray)
                    Text(value, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

// Funciones helper para convertir valores a texto
fun getHumedadText(value: Int) = when(value) {
    0 -> "No"
    1 -> "Leve"
    2 -> "Moderada"
    3 -> "Severa"
    else -> ""
}

fun getMohoText(value: Int) = when(value) {
    0 -> "No"
    2 -> "Pequeñas zonas"
    3 -> "Varias zonas"
    4 -> "Extenso"
    else -> ""
}

fun getOlorText(value: Int) = when(value) {
    0 -> "No"
    1 -> "Ocasional"
    2 -> "Frecuente"
    3 -> "Permanente"
    else -> ""
}

fun getVentilacionText(value: Int) = when(value) {
    0 -> "Excelente"
    1 -> "Aceptable"
    2 -> "Deficiente"
    3 -> "Sin ventilación"
    else -> ""
}

fun getHorasText(value: Int) = when(value) {
    0 -> "< 1 hora"
    1 -> "1-4 horas"
    2 -> "4-8 horas"
    3 -> "> 8 horas"
    else -> ""
}

fun getFrecuenciaText(value: Int) = when(value) {
    0 -> "Ocasional"
    1 -> "1-2 días"
    2 -> "3-5 días"
    3 -> "Diario"
    else -> ""
}

fun getPoblacionText(value: Int) = when(value) {
    0 -> "No"
    2 -> if (value == 2) "Niños o Adultos mayores" else ""
    3 -> "Ambos"
    else -> ""
}