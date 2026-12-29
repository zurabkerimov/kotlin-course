# Kotlin Course

[Русский](#русский) | [English](#english)

## Русский

Пять заданий за семестр по Kotlin и Android. Первые два — одна игра в двух версиях. Остальные три приложения написаны на Jetpack Compose.

| № | Задание | Что внутри |
|---|---|---|
| 1 | [«7 дней до вторжения»](seven-days/) | Консольная игра на Kotlin с ресурсами, случайными событиями и историей ходов |
| 2 | [«7 дней до вторжения» на Android](seven-days/android/) | XML-разметка, фрагменты и диалог поддержки союзников |
| 3 | [Карточка персонажа](character-card/) | Редактор карточки Гарруса Вакариана с характеристиками и инвентарём |
| 4 | [Квиз по Mass Effect](mass-effect-quiz/) | Пять вопросов по сюжету первой части, подсчёт очков и звание за результат |
| 5 | [Трекер воды](water-tracker/) | Дневная цель, быстрые действия и сохранение данных в Preferences DataStore |

### Запуск

Для первого задания запустите `main` в [Player.kt](seven-days/Player.kt). В [описании игры](seven-days/) есть команды для терминала и примеры прохождения.

Каждое Android-приложение — отдельный проект. Скачайте репозиторий и откройте в Android Studio папку нужного задания с файлом `settings.gradle.kts`. Для задания №2 это `seven-days/android`. Установите Android SDK Platform 37, дождитесь синхронизации Gradle и запустите модуль `app`.

## English

Five Kotlin and Android assignments from one semester. The first two are versions of the same game. The other three use Jetpack Compose.

| No. | Assignment | What's inside |
|---|---|---|
| 1 | [Seven Days to the Invasion](seven-days/) | A Kotlin console game with resource management, random events and a turn history |
| 2 | [Seven Days on Android](seven-days/android/) | XML layouts, fragments and an allied support dialog |
| 3 | [Character Card](character-card/) | A character editor for Garrus Vakarian with attributes and an inventory |
| 4 | [Mass Effect Quiz](mass-effect-quiz/) | Five questions about the first game, with a final score and rank |
| 5 | [Water Tracker](water-tracker/) | A daily goal, quick actions and local storage with Preferences DataStore |

### Running the projects

For assignment 1, run `main` in [Player.kt](seven-days/Player.kt). The [game README](seven-days/#english) includes terminal commands and sample playthroughs.

Each Android app is a separate project. Download the repository and open the assignment folder containing `settings.gradle.kts` in Android Studio. For assignment 2, open `seven-days/android`. Install Android SDK Platform 37, sync Gradle and run the `app` module.
