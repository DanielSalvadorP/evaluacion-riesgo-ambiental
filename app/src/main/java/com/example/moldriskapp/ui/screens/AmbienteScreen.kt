package com.example.moldriskapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.moldriskapp.ui.components.QuestionCard
import com.example.moldriskapp.ui.navigation.Routes
import com.example.moldriskapp.viewmodel.QuestionnaireViewModel

@Composable
fun AmbienteScreen(
    navController: NavController,
    viewModel: QuestionnaireViewModel
) {
    var humedadVisible by remember { mutableStateOf(0) }
    var mohoVisible by remember { mutableStateOf(0) }
    var olorHumedad by remember { mutableStateOf(0) }
    var ventilacion by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Text("Bloque 1 de 3", color = Color.Gray)
        LinearProgressIndicator(
            progress = { 0.33f },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Condiciones del Ambiente",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Peso: 40%",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Pregunta 1
        QuestionCard(
            question = "¿Observa paredes o techos con manchas de humedad?",
            options = listOf("No", "Leve", "Moderada", "Severa"),
            selectedIndex = humedadVisible,
            onSelectionChange = { humedadVisible = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Pregunta 2
        QuestionCard(
            question = "¿Observa moho negro, verde o blanco en superficies?",
            options = listOf("No", "Pequeñas zonas", "Varias zonas", "Extenso"),
            selectedIndex = mohoVisible,
            onSelectionChange = { mohoVisible = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Pregunta 3
        QuestionCard(
            question = "¿Percibe olor persistente a humedad?",
            options = listOf("No", "Ocasional", "Frecuente", "Permanente"),
            selectedIndex = olorHumedad,
            onSelectionChange = { olorHumedad = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Pregunta 4
        QuestionCard(
            question = "Ventilación del espacio",
            options = listOf("Excelente", "Aceptable", "Deficiente", "Sin ventilación"),
            selectedIndex = ventilacion,
            onSelectionChange = { ventilacion = it }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Botones
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OutlinedButton(
                onClick = { navController.popBackStack() }
            ) {
                Text("Cancelar")
            }

            Button(
                onClick = {
                    viewModel.updateAmbiente(
                        humedadVisible = humedadVisible,
                        mohoVisible = mohoVisible,
                        olorHumedad = olorHumedad,
                        ventilacion = ventilacion
                    )
                    navController.navigate(Routes.EXPOSICION)
                }
            ) {
                Text("Siguiente")
            }
        }
    }
}