# Seven Days to the Invasion

[Русский](#русский) | [English](#english)

## Русский

Игра на Kotlin для [Android](android/) и консоли. К колонии приближается флот противника, и у игрока есть семь дней, чтобы подготовиться к вторжению.

## Правила

В начале партии есть 100 единиц бюджета, 10 единиц энергии и 0 очков готовности. Чтобы победить, к концу седьмого дня нужно набрать не меньше 100 очков готовности и сохранить положительные бюджет и энергию. Если любой из этих ресурсов опустится до нуля или ниже, игра закончится поражением.

Каждый день игрок выбирает одно действие:

- **Work** — потратить 4 энергии и получить 18 готовности.
- **Invest** — потратить 30 бюджета и получить 12 готовности.
- **Rest** — восстановить до 4 энергии, максимум до 10.

После действия происходит случайное событие. Одни события имеют фиксированный эффект, а исход других зависит от текущих ресурсов или готовности. Событие не повторяется в одной партии. Если два раза подряд выбрать одно и то же действие, для которого не хватает ресурсов, наступит поражение.

## Особое правило: поддержка союзников

Начиная с третьего дня, один раз за партию можно запросить поддержку союзников: 20 единиц бюджета или до 4 единиц энергии. Энергия не может превысить 10, поэтому при полном запасе этот вариант недоступен. Поддержка не тратит день: после неё игрок выбирает обычное действие. Из меню поддержки можно выйти, не расходуя её.

## Android

Откройте папку [seven-days/android](android/) в Android Studio, дождитесь синхронизации Gradle и запустите модуль **app** на устройстве или эмуляторе с Android 7.0 (API 24) или новее. Для сборки нужен Android SDK 37.

[XML-разметка](android/app/src/main/res/layout/) и [фрагменты](android/app/src/main/java/com/zurabkerimov/sevendays/ui/).

## Запуск в консоли

Нужны JDK и компилятор Kotlin/JVM. Из папки `seven-days` выполните:

```bash
kotlinc Player.kt -include-runtime -d seven-days.jar
java -jar seven-days.jar
```

В IntelliJ IDEA также можно открыть `Player.kt` в Kotlin/JVM-проекте и запустить функцию `main`.

## Файлы

- [Player.kt](Player.kt) — код игры.
- [playthrough-win.txt](playthrough-win.txt) — пример победного прохождения.
- [playthrough-loss.txt](playthrough-loss.txt) — пример проигрышного прохождения.

События выбираются случайно, поэтому при повторении тех же действий партия может сложиться иначе.

---

## English

A Kotlin game for [Android](android/) and the console about preparing a colony for an approaching enemy fleet. You have seven days to get ready for the invasion.

### Rules

You start with 100 budget, 10 energy and 0 readiness. To win, reach at least 100 readiness by the end of day seven while keeping both budget and energy above zero. If either resource falls to zero or below, the game ends in defeat.

Choose one action each day:

- **Work** — spend 4 energy to gain 18 readiness.
- **Invest** — spend 30 budget to gain 12 readiness.
- **Rest** — recover up to 4 energy, up to a maximum of 10.

After the action, a random event occurs. Some events have fixed effects, while others depend on your resources or readiness. Events do not repeat within a game. Selecting the same unavailable action twice in a row ends the game in defeat.

### Special rule: allied support

Starting on day three, you may request allied support once per game. Choose 20 budget or up to 4 energy. Energy cannot exceed 10, so energy support is unavailable when it is full. Support does not use a day: you still choose a regular action afterward. You can also leave the support menu without using it.

### Android

Open [seven-days/android](android/) in Android Studio, sync Gradle and run **app** on API 24 or later. Building requires Android SDK 37. The app uses XML layouts, three fragments and a support dialog.

### Running the console game

You need a JDK and the Kotlin/JVM compiler. Run these commands from the `seven-days` directory:

```bash
kotlinc Player.kt -include-runtime -d seven-days.jar
java -jar seven-days.jar
```

In IntelliJ IDEA, you can also open `Player.kt` in a Kotlin/JVM project and run the `main` function.

### Files

- [Player.kt](Player.kt) — the game source code.
- [playthrough-win.txt](playthrough-win.txt) — an example winning playthrough.
- [playthrough-loss.txt](playthrough-loss.txt) — an example losing playthrough.

Events are random, so the same actions may lead to a different result in another game.
