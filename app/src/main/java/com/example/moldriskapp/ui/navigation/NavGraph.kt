package com.example.moldriskapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.moldriskapp.ui.screens.AmbienteScreen
import com.example.moldriskapp.ui.screens.ExposicionScreen
import com.example.moldriskapp.ui.screens.ResultadoScreen
import com.example.moldriskapp.ui.screens.SintomasScreen
import com.example.moldriskapp.ui.screens.WelcomeScreen
import com.example.moldriskapp.viewmodel.QuestionnaireViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: QuestionnaireViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Routes.WELCOME
    ) {
        composable(Routes.WELCOME) {
            WelcomeScreen(navController)
        }
        composable(Routes.AMBIENTE) {
            AmbienteScreen(navController, viewModel)
        }
        composable(Routes.EXPOSICION) {
            ExposicionScreen(navController, viewModel)
        }
        composable(Routes.SINTOMAS) {
            SintomasScreen(navController, viewModel)
        }
        composable(Routes.RESULTADO) {
            ResultadoScreen(navController, viewModel)
        }
    }
}