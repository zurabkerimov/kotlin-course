# Seven Days to the Invasion · Android

[Русский](#русский) | [English](#english) | [Kotlin Course](../../)

## Русский

**Задание №2.** Android-версия [консольной игры](../). За семь дней нужно набрать 100 очков готовности и сохранить запас энергии и денег.

Нажмите **Start game** и выберите действие на день. **Work** расходует энергию, **Invest** расходует бюджет, **Rest** восстанавливает энергию. С третьего дня по кнопке **Request support** можно запросить помощь союзников один раз за партию. В конце партии откроется отчёт с историей ходов и расходом ресурсов.

### Код

- [XML-разметка](app/src/main/res/layout/) и [фрагменты](app/src/main/java/com/zurabkerimov/sevendays/ui/) отвечают за меню, игру, отчёт и диалог поддержки.
- [Игровая логика](app/src/main/java/com/zurabkerimov/sevendays/game/) обрабатывает действия, события и условия победы.
- [GameTest.kt](app/src/test/java/com/zurabkerimov/sevendays/GameTest.kt) проверяет правила игры, в том числе расход последней энергии и повтор недоступного действия.

### Запуск

Откройте `seven-days/android` в Android Studio и запустите `app`. Для сборки нужен Android SDK Platform 37, для запуска — Android 7.0 (API 24) или новее. Тесты можно запустить из `GameTest.kt`.

## English

**Assignment 2.** An Android port of the [console game](../#english). Reach 100 readiness in seven days while keeping energy and budget above zero.

Tap **Start game** and choose one action per day. **Work** costs energy, **Invest** costs money and **Rest** restores energy. From day three, **Request support** lets you ask allies for help once per game. The final report lists each turn and the resources spent.

### Code

- [XML layouts](app/src/main/res/layout/) and [fragments](app/src/main/java/com/zurabkerimov/sevendays/ui/) implement the menu, game, report and support dialog.
- The [game logic](app/src/main/java/com/zurabkerimov/sevendays/game/) handles actions, events and victory conditions.
- [GameTest.kt](app/src/test/java/com/zurabkerimov/sevendays/GameTest.kt) covers the rules, including spending the last energy point and repeating an unavailable action.

### Running the app

Open `seven-days/android` in Android Studio and run `app`. Build with Android SDK Platform 37 and use Android 7.0 (API 24) or later. Run the tests from `GameTest.kt`.
