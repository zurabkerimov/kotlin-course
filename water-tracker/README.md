# Water Tracker

[Русский](#русский) | [English](#english) | [Kotlin Course](../)

## Русский

**Задание №5.** Трекер воды на Jetpack Compose. На главном экране видно, сколько воды выпито за день и сколько осталось до цели.

- **Главный экран.** В списке `LazyColumn` можно добавить стакан (200 мл), кружку (300 мл) или бутылку (500 мл). Нажмите кнопку с объёмом, чтобы учесть порцию. **Сбросить** обнуляет только сегодняшний прогресс.
- **Детали.** Нажмите на название порции, чтобы посмотреть её объём. Кнопка **Поделиться** открывает системное меню Android с текстом о порции и дневной цели.
- **Настройки.** Укажите имя, задайте цель в миллилитрах, выберите светлую или тёмную тему и нажмите **Сохранить**.

По умолчанию цель составляет 2000 мл. После перезапуска приложения настройки и прогресс сохраняются. С началом нового дня счётчик возвращается к нулю.

### Как устроен проект

- [model](app/src/main/java/com/zurabkerimov/watertracker/model/) — данные пользователя и размеры порций.
- [WaterRepository](app/src/main/java/com/zurabkerimov/watertracker/data/WaterRepository.kt) — чтение и запись в Preferences DataStore, учёт даты.
- [WaterViewModel](app/src/main/java/com/zurabkerimov/watertracker/ui/viewModel/WaterViewModel.kt) — единое состояние `UiState` и обработка действий пользователя.
- [AppNavHost](app/src/main/java/com/zurabkerimov/watertracker/ui/navigation/AppNavHost.kt) — переходы между [экранами](app/src/main/java/com/zurabkerimov/watertracker/ui/screens/) по маршрутам `@Serializable`. В детали передаётся `id` порции.
- [ShareWater.kt](app/src/main/java/com/zurabkerimov/watertracker/util/ShareWater.kt) — отправка текста через `Intent.ACTION_SEND`.

### Запуск

Откройте `water-tracker` в Android Studio и запустите `app`. Для сборки нужен Android SDK Platform 37, для запуска — Android 8.0 (API 26) или новее.

## English

**Assignment 5.** A water intake tracker built with Jetpack Compose. The home screen shows how much water you have logged today and how much remains to reach your goal.

- **Home.** Tap a volume button in the `LazyColumn` to log a glass (200 ml), mug (300 ml) or bottle (500 ml). Reset clears only today's progress.
- **Details.** Tap a serving name to see its volume. The share button opens the Android share sheet with the serving size and daily goal.
- **Settings.** Enter your name, set a goal in millilitres, choose a light or dark theme and tap **Сохранить**.

The default goal is 2,000 ml. Settings and progress survive app restarts. The counter resets at the start of each new day.

### Project structure

- [model](app/src/main/java/com/zurabkerimov/watertracker/model/) defines the user data and serving sizes.
- [WaterRepository](app/src/main/java/com/zurabkerimov/watertracker/data/WaterRepository.kt) reads and writes Preferences DataStore and tracks the date.
- [WaterViewModel](app/src/main/java/com/zurabkerimov/watertracker/ui/viewModel/WaterViewModel.kt) exposes a single `UiState` and handles user actions.
- [AppNavHost](app/src/main/java/com/zurabkerimov/watertracker/ui/navigation/AppNavHost.kt) connects the [screens](app/src/main/java/com/zurabkerimov/watertracker/ui/screens/) with `@Serializable` routes. The details route takes a serving `id`.
- [ShareWater.kt](app/src/main/java/com/zurabkerimov/watertracker/util/ShareWater.kt) shares text using `Intent.ACTION_SEND`.

### Running the app

Open `water-tracker` in Android Studio and run `app`. Build with Android SDK Platform 37 and use Android 8.0 (API 26) or later.
