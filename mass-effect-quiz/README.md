# Mass Effect Quiz

[Русский](#русский) | [English](#english) | [Kotlin Course](../)

## Русский

**Задание №4.** Пять вопросов по сюжету первой Mass Effect. В каждом вопросе три варианта ответа. За правильный ответ начисляется одно очко.

1. Введите имя игрока. Кнопка **Начать квиз** неактивна, если поле пустое или содержит только пробелы.
2. Выберите ответ, чтобы перейти к следующему вопросу. При повороте экрана сохраняются имя, текущий вопрос и счёт.
3. После пятого ответа появятся итоговый счёт и звание. За пять правильных ответов игрок получает звание **СПЕКТР**.

С экрана результатов кнопка **Назад** возвращает к вводу имени. **Пройти заново** сбрасывает имя, счёт и номер вопроса.

### Код и запуск

[QuizViewModel.kt](app/src/main/java/com/zurabkerimov/masseffectquiz/QuizViewModel.kt) содержит вопросы и логику подсчёта очков. В [MainActivity.kt](app/src/main/java/com/zurabkerimov/masseffectquiz/MainActivity.kt) три экрана получают данные из `StateFlow` через `collectAsState()`. При переходе к результату `popUpTo` убирает экран вопросов из стека.

Откройте `mass-effect-quiz` в Android Studio и запустите `app`. Для сборки нужен Android SDK Platform 37, для запуска — Android 7.0 (API 24) или новее.

## English

**Assignment 4.** Five questions about the story of the first Mass Effect game. Each question has three choices. Each correct answer earns one point.

1. Enter a player name. The start button stays disabled if the field is empty or contains only whitespace.
2. Select an answer to advance. Rotating the device preserves the name, current question and score.
3. After the fifth answer, the results screen shows the score and rank. A perfect score earns the **Spectre** rank.

From the results screen, **Back** returns to the name field. **Пройти заново** clears the name, score and question progress.

### Code and setup

[QuizViewModel.kt](app/src/main/java/com/zurabkerimov/masseffectquiz/QuizViewModel.kt) contains the questions and scoring logic. In [MainActivity.kt](app/src/main/java/com/zurabkerimov/masseffectquiz/MainActivity.kt), `collectAsState()` reads the quiz state from `StateFlow` for the three screens. When the quiz ends, `popUpTo` removes the question screen from the back stack.

Open `mass-effect-quiz` in Android Studio and run `app`. Build with Android SDK Platform 37 and use Android 7.0 (API 24) or later.
