package com.example.moldriskapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.moldriskapp.data.*
import com.example.moldriskapp.ui.navigation.Routes
import com.example.moldriskapp.viewmodel.QuestionnaireViewModel

@Composable
fun ResultadoScreen(
    navController: NavController,
    viewModel: QuestionnaireViewModel
) {
    val data by viewModel.data.collectAsState()
    val resultado = data.calcularScore()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        // Indicador de nivel
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = resultado.nivel.color.copy(alpha = 0.2f)
            )
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Nivel de Riesgo",
                    fontSize = 16.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = resultado.nivel.displayName,
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    color = resultado.nivel.color
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "${resultado.totalScore.toInt()} / 100",
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Desglose por dimensión
        Text(
            text = "Desglose por dimensión",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Start)
        )

        Spacer(modifier = Modifier.height(16.dp))

        DimensionCard(
            titulo = "Ambiente",
            puntos = resultado.ambienteScore.toInt(),
            maxPuntos = 40,
            color = Color(0xFF2196F3)
        )

        Spacer(modifier = Modifier.height(12.dp))

        DimensionCard(
            titulo = "Exposición",
            puntos = resultado.exposicionScore.toInt(),
            maxPuntos = 30,
            color = Color(0xFFFF9800)
        )

        Spacer(modifier = Modifier.height(12.dp))

        DimensionCard(
            titulo = "Síntomas",
            puntos = resultado.sintomasScore.toInt(),
            maxPuntos = 30,
            color = Color(0xFFF44336)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Recomendaciones
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Recomendaciones",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(12.dp))

                when (resultado.nivel) {
                    NivelRiesgo.BAJO -> {
                        Text("• Mantener condiciones actuales")
                        Text("• Revisión periódica recomendada")
                    }
                    NivelRiesgo.MODERADO -> {
                        Text("• Mejorar ventilación del espacio")
                        Text("• Monitorear síntomas regularmente")
                        Text("• Considerar deshumidificador")
                    }
                    NivelRiesgo.ALTO -> {
                        Text("• Acción inmediata requerida")
                        Text("• Consulta profesional recomendada")
                        Text("• Reducir tiempo de exposición")
                        Text("• Eliminar fuentes de humedad")
                    }
                    NivelRiesgo.CRITICO -> {
                        Text("⚠️ ACCIÓN URGENTE NECESARIA", fontWeight = FontWeight.Bold)
                        Text("• Consulta médica inmediata")
                        Text("• Inspección profesional del espacio")
                        Text("• Considerar reubicación temporal")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                viewModel.reset()
                navController.navigate(Routes.WELCOME) {
                    popUpTo(Routes.WELCOME) { inclusive = true }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text("Nueva Evaluación", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Column {
            Button(
                onClick = {
                    viewModel.saveEvaluation()  // ← Guardar evaluación
                    viewModel.reset()
                    navController.navigate(Routes.WELCOME) {
                        popUpTo(Routes.WELCOME) { inclusive = true }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Icon(Icons.Default.Save, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Guardar y Finalizar", fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = {
                    viewModel.reset()
                    navController.navigate(Routes.WELCOME) {
                        popUpTo(Routes.WELCOME) { inclusive = true }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("Finalizar sin guardar", fontSize = 18.sp)
            }
        }
    }
}

@Composable
fun DimensionCard(
    titulo: String,
    puntos: Int,
    maxPuntos: Int,
    color: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = titulo,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = "$puntos / $maxPuntos",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = color
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { puntos / maxPuntos.toFloat() },
                modifier = Modifier.fillMaxWidth(),
                color = color,
            )
        }
    }
}