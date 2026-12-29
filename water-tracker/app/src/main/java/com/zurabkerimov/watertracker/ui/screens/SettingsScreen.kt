package com.zurabkerimov.watertracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.zurabkerimov.watertracker.model.WaterData

@Composable
fun SettingsScreen(
    water: WaterData,
    onSave: (String, Int, Boolean) -> Unit,
    onBack: () -> Unit
) {
    var name by rememberSaveable { mutableStateOf(water.name) }
    var goal by rememberSaveable { mutableStateOf(water.goalMl.toString()) }
    var darkTheme by rememberSaveable { mutableStateOf(water.darkTheme) }
    val goalMl = goal.toIntOrNull()?.takeIf { it > 0 }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TextButton(onClick = onBack) { Text("Назад") }
        Text("Настройки", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Имя") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = goal,
            onValueChange = { goal = it },
            label = { Text("Дневная цель, мл") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            isError = goalMl == null,
            modifier = Modifier.fillMaxWidth()
        )
        if (goalMl == null) {
            Text("Введите целое число больше нуля", color = MaterialTheme.colorScheme.error)
        }
        Row(
            modifier = Modifier.fillMaxWidth().toggleable(
                value = darkTheme,
                role = Role.Switch,
                onValueChange = { darkTheme = it }
            ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Тёмная тема", Modifier.weight(1f))
            Switch(checked = darkTheme, onCheckedChange = null)
        }
        Button(
            enabled = goalMl != null,
            onClick = { if (goalMl != null) onSave(name, goalMl, darkTheme) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Сохранить")
        }
    }
}
