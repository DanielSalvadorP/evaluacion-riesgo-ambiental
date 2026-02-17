package com.example.moldriskapp.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.material3.*

@Composable
fun RadioOption(
    options: List<String>,
    selected: Int,
    onSelect: (Int) -> Unit
) {
    Column {
        options.forEachIndexed { index, text ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selected == index,
                    onClick = { onSelect(index) }
                )
                Text(text)
            }
        }
    }
}
