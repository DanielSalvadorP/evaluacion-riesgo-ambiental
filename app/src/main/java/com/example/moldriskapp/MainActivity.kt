package com.example.moldriskapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.moldriskapp.ui.theme.MoldRiskAppTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.moldriskapp.ui.navigation.NavGraph
import com.example.moldriskapp.viewmodel.QuestionnaireViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MoldRiskAppTheme {

                val navController = rememberNavController()
                val viewModel: QuestionnaireViewModel = viewModel()

                NavGraph(
                    navController = navController,
                    viewModel = viewModel
                )
            }
        }
    }
}