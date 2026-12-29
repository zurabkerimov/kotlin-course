package com.zurabkerimov.masseffectquiz

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

data class Question(
    val text: String,
    val answers: List<String>,
    val correctIndex: Int
)

data class QuizState(
    val name: String = "",
    val questionIndex: Int = 0,
    val score: Int = 0,
    val finished: Boolean = false
)

class QuizViewModel : ViewModel() {
    val questions = listOf(
        Question(
            "Что экипаж «Нормандии» должен был забрать с Иден Прайм?",
            listOf("Ядро гета", "Протеанский маяк", "Яйцо рахни"),
            1
        ),
        Question(
            "Какое доказательство убедило Совет в предательстве Сарена?",
            listOf("Запись разговора с Бенезией", "Отчёт Андерсона", "Показания докера"),
            0
        ),
        Question(
            "На какой планете отряд нашёл Лиару в протеанских руинах?",
            listOf("Ферос", "Новерия", "Терум"),
            2
        ),
        Question(
            "Зачем Сарену понадобилось лекарство от генофага?",
            listOf("Чтобы заключить мир с кроганами", "Чтобы вырастить армию кроганов", "Чтобы спасти колонистов Фероса"),
            1
        ),
        Question(
            "Куда отряд попал через «Канал» на Илосе?",
            listOf("На Цитадель", "На Землю", "На борт «Властелина»"),
            0
        )
    )

    private val _state = MutableStateFlow(QuizState())
    val state = _state.asStateFlow()

    fun changeName(name: String) {
        _state.value = _state.value.copy(name = name)
    }

    fun start() {
        _state.value = QuizState(name = _state.value.name.trim())
    }

    fun answer(questionIndex: Int, answerIndex: Int) {
        val current = _state.value
        if (current.finished || current.questionIndex != questionIndex) return

        val correct = questions[questionIndex].correctIndex == answerIndex
        val last = questionIndex == questions.lastIndex
        _state.value = current.copy(
            score = if (correct) current.score + 1 else current.score,
            questionIndex = if (last) questionIndex else questionIndex + 1,
            finished = last
        )
    }

    fun reset() {
        _state.value = QuizState()
    }
}
