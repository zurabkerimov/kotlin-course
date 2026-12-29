package com.zurabkerimov.watertracker.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.zurabkerimov.watertracker.model.WaterAction
import com.zurabkerimov.watertracker.ui.viewModel.UiState

@Composable
fun HomeScreen(
    state: UiState,
    onAdd: (WaterAction) -> Unit,
    onReset: () -> Unit,
    onDetails: (Int) -> Unit,
    onSettings: () -> Unit
) {
    val water = state.water
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Трекер воды", Modifier.weight(1f), style = MaterialTheme.typography.titleLarge)
                TextButton(onClick = onSettings) { Text("Настройки") }
            }
        }
        item {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(if (water.name.isBlank()) "Выпито сегодня" else "${water.name}, сегодня выпито")
                    Text("${water.amountMl} из ${water.goalMl} мл", style = MaterialTheme.typography.headlineSmall)
                    LinearProgressIndicator(
                        progress = { state.progress },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        val left = water.goalMl - water.amountMl
                        Text(
                            if (left > 0) "Осталось $left мл" else "Цель достигнута",
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(onClick = onReset, enabled = water.amountMl > 0) {
                            Text("Сбросить")
                        }
                    }
                }
            }
        }
        item { Text("Добавить воду", style = MaterialTheme.typography.titleMedium) }
        items(state.actions, key = { it.id }) { action ->
            ListItem(
                headlineContent = { Text(action.title) },
                supportingContent = { Text("Подробнее") },
                trailingContent = {
                    FilledTonalButton(onClick = { onAdd(action) }) {
                        Text("+${action.amountMl} мл")
                    }
                },
                modifier = Modifier.clickable { onDetails(action.id) }
            )
        }
    }
}
