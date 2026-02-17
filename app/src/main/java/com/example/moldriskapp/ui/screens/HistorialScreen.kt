package com.example.moldriskapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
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
import com.example.moldriskapp.data.database.EvaluationEntity
import com.example.moldriskapp.ui.navigation.*
import com.example.moldriskapp.viewmodel.QuestionnaireViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistorialScreen(
    navController: NavController,
    viewModel: QuestionnaireViewModel
) {
    val evaluations by viewModel.allEvaluations.collectAsState()
    val averageScore by viewModel.averageScore.collectAsState()
    val dateFormat = remember { SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()) }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Top Bar
        TopAppBar(
            title = { Text("Historial de Evaluaciones") },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                }
            },
            actions = {
                if (evaluations.isNotEmpty()) {
                    IconButton(onClick = {
                        viewModel.deleteAllEvaluations()
                    }) {
                        Icon(Icons.Default.Delete, contentDescription = "Eliminar todo")
                    }
                }
            }
        )

        if (evaluations.isEmpty()) {
            // Estado vacío
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.History,
                    contentDescription = null,
                    modifier = Modifier.size(80.dp),
                    tint = Color.Gray
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "No hay evaluaciones guardadas",
                    fontSize = 18.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(onClick = { navController.navigate(Routes.AMBIENTE) }) {
                    Text("Realizar primera evaluación")
                }
            }
        } else {
            // Lista de evaluaciones
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                // Estadísticas
                averageScore?.let { avg ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Estadísticas Generales",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text("Total de evaluaciones", fontSize = 12.sp, color = Color.Gray)
                                    Text("${evaluations.size}", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                }
                                Column(horizontalAlignment = Alignment.End) {
                                    Text("Promedio de riesgo", fontSize = 12.sp, color = Color.Gray)
                                    Text("${avg.toInt()}/100", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }

                Text(
                    text = "Historial",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                LazyColumn {
                    items(evaluations) { evaluation ->
                        EvaluationCard(
                            evaluation = evaluation,
                            dateFormat = dateFormat,
                            onClick = {
                                navController.navigate(Routes.detalle(evaluation.id))
                            },
                            onDelete = {
                                viewModel.deleteEvaluation(evaluation)
                            }
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun EvaluationCard(
    evaluation: EvaluationEntity,
    dateFormat: SimpleDateFormat,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    val nivel = NivelRiesgo.valueOf(evaluation.nivelRiesgo)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = dateFormat.format(Date(evaluation.fecha)),
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = nivel.displayName,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = nivel.color
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "${evaluation.totalScore.toInt()}/100",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Row {
                IconButton(onClick = onClick) {
                    Icon(
                        imageVector = Icons.Default.Visibility,
                        contentDescription = "Ver detalles",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Eliminar",
                        tint = Color.Red
                    )
                }
            }
        }
    }
}