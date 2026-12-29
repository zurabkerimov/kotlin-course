package com.zurabkerimov.watertracker.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.zurabkerimov.watertracker.model.WaterAction
import com.zurabkerimov.watertracker.model.WaterData
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import java.time.Duration
import java.time.LocalDate
import java.time.ZonedDateTime

private val Context.dataStore by preferencesDataStore(name = "water")

class WaterRepository(context: Context) {
    private val store = context.applicationContext.dataStore
    private val nameKey = stringPreferencesKey("name")
    private val goalKey = intPreferencesKey("goal_ml")
    private val amountKey = intPreferencesKey("amount_ml")
    private val dayKey = longPreferencesKey("day")
    private val themeKey = booleanPreferencesKey("dark_theme")

    val actions = listOf(
        WaterAction(1, "Стакан", 200),
        WaterAction(2, "Кружка", 300),
        WaterAction(3, "Бутылка", 500)
    )

    // Update the screen at midnight even if the app stays open.
    private val currentDay = flow {
        while (true) {
            val now = ZonedDateTime.now()
            val today = now.toLocalDate()
            emit(today.toEpochDay())
            val midnight = today.plusDays(1).atStartOfDay(now.zone)
            delay(Duration.between(now, midnight).toMillis().coerceAtLeast(1))
        }
    }

    private fun Preferences.amountFor(day: Long): Int {
        return if (this[dayKey] == day) this[amountKey] ?: 0 else 0
    }

    val water = combine(store.data, currentDay) { prefs, today ->
        WaterData(
            name = prefs[nameKey] ?: "",
            goalMl = prefs[goalKey] ?: 2000,
            amountMl = prefs.amountFor(today),
            darkTheme = prefs[themeKey] ?: false
        )
    }

    suspend fun addWater(amountMl: Int) {
        store.edit { prefs ->
            val today = LocalDate.now().toEpochDay()
            val previous = prefs.amountFor(today)
            prefs[dayKey] = today
            prefs[amountKey] = previous + amountMl
        }
    }

    suspend fun reset() {
        store.edit { it[amountKey] = 0 }
    }

    suspend fun saveSettings(name: String, goalMl: Int, darkTheme: Boolean) {
        store.edit { prefs ->
            prefs[nameKey] = name.trim()
            prefs[goalKey] = goalMl
            prefs[themeKey] = darkTheme
        }
    }
}
