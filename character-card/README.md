# Character Card

[Русский](#русский) | [English](#english) | [Kotlin Course](../)

## Русский

**Задание №3.** Одноэкранный редактор карточки персонажа на Jetpack Compose. По умолчанию в карточке показан Гаррус Вакариан из Mass Effect.

- Имя и описание меняются в карточке по мере ввода. Кнопка **Сменить аватар** переключает три портрета.
- На технику, перегрузку и снайперские винтовки выделено 10 очков. В начале распределено 6, ещё 4 свободны. Кнопка **−** возвращает очко в общий запас.
- Чтобы пополнить инвентарь, введите название предмета и нажмите **Добавить**.

В [MainActivity.kt](app/src/main/java/com/zurabkerimov/charactercard/MainActivity.kt) находятся экран, строка характеристики и `@Preview`. Бейдж уровня наложен на аватар через `Box`, предметы выводятся в `LazyColumn`. Экран хранит изменения с помощью `remember`. При пересоздании `Activity` карточка возвращается к исходным значениям.

### Запуск

Откройте `character-card` в Android Studio и запустите `app`. Для сборки нужен Android SDK Platform 37, для запуска — Android 7.0 (API 24) или новее.

## English

**Assignment 3.** A single-screen character editor built with Jetpack Compose. The initial card shows Garrus Vakarian from Mass Effect.

- The name and description update as you type. The avatar button cycles through three portraits.
- Tech, Overload and Sniper Rifles share 10 points. Six are assigned initially, leaving four to spend. Tap **−** to return a point to the pool.
- Enter an item name and tap **Добавить** to add it to the inventory.

[MainActivity.kt](app/src/main/java/com/zurabkerimov/charactercard/MainActivity.kt) contains the screen, the attribute row and the `@Preview` function. A `Box` places the level badge over the avatar. Inventory items appear in a `LazyColumn`. Edits are held in `remember` and reset when the activity is recreated.

### Running the app

Open `character-card` in Android Studio and run `app`. Build with Android SDK Platform 37 and use Android 7.0 (API 24) or later.
