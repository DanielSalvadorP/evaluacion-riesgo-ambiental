package com.example.moldriskapp.ui.screens
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.moldriskapp.ui.navigation.Routes
import com.example.moldriskapp.viewmodel.QuestionnaireViewModel

@Composable
fun SintomasScreen(
    navController: NavController,
    viewModel: QuestionnaireViewModel
) {
    var irritacionOcular by remember { mutableStateOf(false) }
    var congestionNasal by remember { mutableStateOf(false) }
    var tosPersistente by remember { mutableStateOf(false) }
    var fatiga by remember { mutableStateOf(false) }
    var dificultadRespiratoria by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("Bloque 3 de 3", color = Color.Gray)
        LinearProgressIndicator(
            progress = { 1f },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Síntomas",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Peso: 30%",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Seleccione los síntomas presentes:",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(16.dp))

                CheckboxItem(
                    text = "Irritación ocular",
                    checked = irritacionOcular,
                    onCheckedChange = { irritacionOcular = it }
                )

                CheckboxItem(
                    text = "Congestión nasal",
                    checked = congestionNasal,
                    onCheckedChange = { congestionNasal = it }
                )

                CheckboxItem(
                    text = "Tos persistente",
                    checked = tosPersistente,
                    onCheckedChange = { tosPersistente = it }
                )

                CheckboxItem(
                    text = "Fatiga",
                    checked = fatiga,
                    onCheckedChange = { fatiga = it }
                )

                CheckboxItem(
                    text = "Dificultad respiratoria",
                    checked = dificultadRespiratoria,
                    onCheckedChange = { dificultadRespiratoria = it }
                )
            }
        }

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
                    viewModel.updateSintomas(
                        irritacionOcular = irritacionOcular,
                        congestionNasal = congestionNasal,
                        tosPersistente = tosPersistente,
                        fatiga = fatiga,
                        dificultadRespiratoria = dificultadRespiratoria
                    )
                    navController.navigate(Routes.RESULTADO)
                }
            ) {
                Text("Ver Resultados")
            }
        }
    }
}

@Composable
fun CheckboxItem(
    text: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = text)
    }
}