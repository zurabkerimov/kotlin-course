package com.zurabkerimov.masseffectquiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

private val colors = darkColorScheme(
    primary = Color(0xFF8DD5FF),
    background = Color(0xFF0D1824),
    surface = Color(0xFF0D1824)
)

class MainActivity : ComponentActivity() {
    private val quiz: QuizViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = colors) {
                QuizApp(quiz)
            }
        }
    }
}

@Composable
fun QuizApp(quiz: QuizViewModel) {
    val navController = rememberNavController()
    val state by quiz.state.collectAsState()

    Scaffold { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "start",
            modifier = Modifier.padding(innerPadding).imePadding()
        ) {
            composable("start") {
                StartScreen(state.name, quiz::changeName) {
                    quiz.start()
                    navController.navigate("questions")
                }
            }

            composable("questions") {
                val index = state.questionIndex
                QuestionScreen(quiz.questions[index], index + 1, quiz.questions.size) { answer ->
                    quiz.answer(index, answer)
                }
                LaunchedEffect(state.finished) {
                    if (state.finished) {
                        navController.navigate("result") {
                            popUpTo("questions") { inclusive = true }
                        }
                    }
                }
            }

            composable("result") {
                ResultScreen(state.name, state.score, quiz.questions.size) {
                    quiz.reset()
                    navController.navigate("start") {
                        popUpTo("start") { inclusive = true }
                    }
                }
            }
        }
    }
}

@Composable
fun StartScreen(name: String, onNameChange: (String) -> Unit, onStart: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Text("Mass Effect", style = MaterialTheme.typography.headlineLarge)
        Text("Что ты помнишь о сюжете первой части?")
        OutlinedTextField(
            value = name,
            onValueChange = onNameChange,
            label = { Text("Имя игрока") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
            modifier = Modifier.fillMaxWidth()
        )
        Button(onClick = onStart, enabled = name.isNotBlank(), modifier = Modifier.fillMaxWidth()) {
            Text("Начать квиз")
        }
    }
}

@Composable
fun QuestionScreen(question: Question, number: Int, total: Int, onAnswer: (Int) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
    ) {
        Text("Вопрос $number из $total", color = MaterialTheme.colorScheme.primary)
        LinearProgressIndicator(
            progress = { number.toFloat() / total },
            modifier = Modifier.fillMaxWidth()
        )
        Text(question.text, style = MaterialTheme.typography.headlineSmall)
        question.answers.forEachIndexed { index, text ->
            OutlinedButton(onClick = { onAnswer(index) }, modifier = Modifier.fillMaxWidth()) {
                Text(text)
            }
        }
    }
}

@Composable
fun ResultScreen(name: String, score: Int, total: Int, onRestart: () -> Unit) {
    val rank = when (score) {
        total -> "СПЕКТР"
        4 -> "Ветеран Альянса"
        2, 3 -> "Солдат Альянса"
        else -> "Новобранец"
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Text("$name, твой результат", style = MaterialTheme.typography.headlineSmall)
        Text("$score из $total", style = MaterialTheme.typography.headlineLarge)
        Text("Звание — $rank", color = MaterialTheme.colorScheme.primary)
        Button(onClick = onRestart, modifier = Modifier.fillMaxWidth()) {
            Text("Пройти заново")
        }
    }
}
