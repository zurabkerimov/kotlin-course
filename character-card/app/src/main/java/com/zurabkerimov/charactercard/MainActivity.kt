package com.zurabkerimov.charactercard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private val colors = darkColorScheme(
    primary = Color(0xFF8DD5FF),
    background = Color(0xFF0D1824),
    surface = Color(0xFF0D1824),
    surfaceVariant = Color(0xFF20384E)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = colors) {
                Surface { CharacterCard() }
            }
        }
    }
}

@Composable
fun CharacterCard() {
    val avatars = listOf(R.drawable.garrus_1, R.drawable.garrus_2, R.drawable.garrus_3)
    var avatar by remember { mutableStateOf(0) }
    val resources = LocalContext.current.resources
    val portrait = remember(avatar) {
        val options = BitmapFactory.Options().apply {
            inSampleSize = if (avatar == 1) 1 else 4
        }
        val image = BitmapFactory.decodeResource(resources, avatars[avatar], options)
        // Keep the face centered inside the circular frame.
        when (avatar) {
            0 -> Bitmap.createBitmap(image, 18, 38, 510, 510)
            1 -> Bitmap.createBitmap(image, 92, 0, 286, 286)
            else -> Bitmap.createBitmap(image, 416, 0, 240, 240)
        }.asImageBitmap()
    }
    var name by remember { mutableStateOf("Гаррус Вакариан") }
    var description by remember { mutableStateOf("Турианец, снайпер и специалист по оружию") }
    var sniperRifles by remember { mutableStateOf(3) }
    var tech by remember { mutableStateOf(2) }
    var overload by remember { mutableStateOf(1) }
    val points = 10 - tech - overload - sniperRifles
    var inventory by remember { mutableStateOf(listOf("Снайперская винтовка M-92 «Богомол»", "Визор")) }
    var newItem by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier.fillMaxSize().systemBarsPadding().imePadding(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box {
                        Image(
                            bitmap = portrait,
                            contentDescription = "Аватар",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.size(96.dp)
                                .clip(CircleShape)
                                .border(2.dp, MaterialTheme.colorScheme.primary, CircleShape)
                        )
                        Badge(Modifier.align(Alignment.BottomEnd)) {
                            Text("Ур. 1")
                        }
                    }
                    Column(Modifier.padding(start = 16.dp)) {
                        Text(name, style = MaterialTheme.typography.titleLarge)
                        Text(description)
                    }
                }
            }
        }
        item {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Имя") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Описание") },
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            Button(onClick = { avatar = (avatar + 1) % avatars.size }) {
                Text("Сменить аватар")
            }
        }
        item {
            Text("Свободных очков: $points")
            StatRow("Техника", tech, points) { tech = it }
            StatRow("Перегрузка", overload, points) { overload = it }
            StatRow("Снайперские винтовки", sniperRifles, points) { sniperRifles = it }
        }
        item {
            Text("Инвентарь", style = MaterialTheme.typography.titleMedium)
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = newItem,
                    onValueChange = { newItem = it },
                    label = { Text("Предмет") },
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )
                Spacer(Modifier.width(8.dp))
                Button(
                    enabled = newItem.isNotBlank(),
                    onClick = {
                        inventory = inventory + newItem.trim()
                        newItem = ""
                    }
                ) {
                    Text("Добавить")
                }
            }
        }
        items(inventory) { item ->
            Text(item)
        }
    }
}

@Composable
fun StatRow(title: String, value: Int, points: Int, onChange: (Int) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(title, Modifier.weight(1f))
        TextButton(onClick = { onChange(value - 1) }, enabled = value > 0) {
            Text("−")
        }
        Text(value.toString())
        TextButton(onClick = { onChange(value + 1) }, enabled = points > 0) {
            Text("+")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CharacterCardPreview() {
    MaterialTheme(colorScheme = colors) {
        Surface { CharacterCard() }
    }
}
