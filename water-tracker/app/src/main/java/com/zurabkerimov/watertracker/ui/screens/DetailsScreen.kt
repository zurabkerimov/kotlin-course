package com.zurabkerimov.watertracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.zurabkerimov.watertracker.model.WaterAction

@Composable
fun DetailsScreen(action: WaterAction, goalMl: Int, onShare: () -> Unit, onBack: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TextButton(onClick = onBack) { Text("Назад") }
        Text("${action.title} воды", style = MaterialTheme.typography.headlineMedium)
        Text("Объём порции — ${action.amountMl} мл")
        Text("Дневная цель — $goalMl мл")
        Button(onClick = onShare) { Text("Поделиться") }
    }
}
