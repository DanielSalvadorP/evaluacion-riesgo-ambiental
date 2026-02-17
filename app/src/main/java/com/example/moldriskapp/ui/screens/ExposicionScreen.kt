package com.example.moldriskapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
fun ExposicionScreen(
    navController: NavController,
    viewModel: QuestionnaireViewModel
) {
    var horasDiarias by remember { mutableStateOf(0) }
    var frecuenciaSemanal by remember { mutableStateOf(0) }
    var poblacionVulnerable by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("Bloque 2 de 3", color = Color.Gray)
        LinearProgressIndicator(
            progress = { 0.66f },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Exposición",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Peso: 30%",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        QuestionCard(
            question = "Horas diarias en el espacio",
            options = listOf("< 1 hora", "1-4 horas", "4-8 horas", "> 8 horas"),
            selectedIndex = horasDiarias,
            onSelectionChange = { horasDiarias = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        QuestionCard(
            question = "Frecuencia semanal",
            options = listOf("Ocasional", "1-2 días", "3-5 días", "Diario"),
            selectedIndex = frecuenciaSemanal,
            onSelectionChange = { frecuenciaSemanal = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        QuestionCard(
            question = "Población vulnerable presente",
            options = listOf("No", "Niños", "Adultos mayores", "Ambos"),
            selectedIndex = poblacionVulnerable,
            onSelectionChange = { poblacionVulnerable = it }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OutlinedButton(
                onClick = { navController.popBackStack() }
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                Spacer(modifier = Modifier.width(4.dp))
                Text("Anterior")
            }

            Button(
                onClick = {
                    viewModel.updateExposicion(
                        horasDiarias = horasDiarias,
                        frecuenciaSemanal = frecuenciaSemanal,
                        poblacionVulnerable = poblacionVulnerable
                    )
                    navController.navigate(Routes.SINTOMAS)
                }
            ) {
                Text("Siguiente")
            }
        }
    }
}