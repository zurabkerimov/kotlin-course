# Seven Days to the Invasion

[Русский](#русский) | [English](#english) | [Kotlin Course](../)

## Русский

**Задание №1.** Консольная игра на Kotlin. До вторжения осталось семь дней. Чтобы защитить колонию, нужно набрать минимум 100 очков готовности к концу седьмого дня и сохранить бюджет и энергию выше нуля.

[Android-версия игры — задание №2](android/)

### Как играть

В начале партии у вас 100 единиц бюджета, 10 единиц энергии и 0 очков готовности. Каждый день введите номер одного действия.

| Ввод | Действие | Результат |
|---|---|---|
| 1 | Work | −4 энергии, +18 готовности |
| 2 | Invest | −30 бюджета, +12 готовности |
| 3 | Rest | До +4 энергии, максимум 10 |

Если бюджет или энергия заканчиваются, партия сразу проиграна. Если ресурсов на действие не хватает, можно выбрать другое. Повтор той же неудачной попытки подряд приводит к поражению.

Если после действия остались и деньги, и энергия, происходит одно из 16 случайных событий. Некоторые зависят от запаса ресурсов или готовности колонии. За одну партию событие не повторяется.

С третьего дня пункт **4** открывает меню поддержки союзников. Один раз за игру можно получить 20 единиц бюджета или до 4 единиц энергии. При полной энергии доступен только бюджет. Поддержка не расходует ход. Чтобы выйти из меню без запроса, введите **0**.

### Запуск

Откройте [Player.kt](Player.kt) в проекте Kotlin/JVM в IntelliJ IDEA и запустите `main`. Если установлены JDK и компилятор Kotlin, можно выполнить эти команды из папки `seven-days`.

```bash
kotlinc Player.kt -include-runtime -d seven-days.jar
java -jar seven-days.jar
```

### Примеры прохождения

- [Победа](playthrough-win.txt) — 134 очка готовности, 30 единиц бюджета и 5 единиц энергии.
- [Поражение](playthrough-loss.txt) — игрок дважды подряд выбрал одно и то же недоступное действие.

События выпадают случайно, поэтому одинаковые действия могут привести к разным результатам.

## English

**Assignment 1.** A Kotlin console game. You have seven days to prepare the colony for an invasion. Reach at least 100 readiness by the end of day seven and keep both budget and energy above zero.

[Android version — assignment 2](android/#english)

### How to play

You start with 100 budget, 10 energy and 0 readiness. Enter one action number each day.

| Input | Action | Effect |
|---|---|---|
| 1 | Work | −4 energy, +18 readiness |
| 2 | Invest | −30 budget, +12 readiness |
| 3 | Rest | Recover up to 4 energy, capped at 10 |

Running out of budget or energy ends the game immediately. If you cannot afford an action, you can choose another one. Trying the same unavailable action twice in a row ends the game in defeat.

If you still have both money and energy after your action, one of 16 random events occurs. Some outcomes depend on your resources or readiness. Events never repeat within a game.

From day three, enter **4** to request allied support. Once per game, you can gain 20 budget or recover up to 4 energy without using a turn. Only budget support is available at full energy. Enter **0** to leave the menu without using support.

### Running the game

Open [Player.kt](Player.kt) in a Kotlin/JVM project in IntelliJ IDEA and run `main`. With the JDK and Kotlin compiler installed, you can also run these commands from `seven-days`.

```bash
kotlinc Player.kt -include-runtime -d seven-days.jar
java -jar seven-days.jar
```

### Sample playthroughs

- [Victory](playthrough-win.txt) — 134 readiness, 30 budget and 5 energy.
- [Defeat](playthrough-loss.txt) — the player tried the same unavailable action twice in a row.

Random events can change the outcome even if you repeat the same moves.
