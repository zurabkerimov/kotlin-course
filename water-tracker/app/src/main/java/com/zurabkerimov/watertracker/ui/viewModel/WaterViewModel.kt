package com.zurabkerimov.watertracker.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zurabkerimov.watertracker.data.WaterRepository
import com.zurabkerimov.watertracker.model.WaterAction
import com.zurabkerimov.watertracker.model.WaterData
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class UiState(
    val water: WaterData,
    val actions: List<WaterAction>
) {
    val progress: Float
        get() = (water.amountMl.toFloat() / water.goalMl).coerceIn(0f, 1f)
}

class WaterViewModel(private val repository: WaterRepository) : ViewModel() {
    val uiState: StateFlow<UiState?> = repository.water
        .map { water -> UiState(water, repository.actions) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(), null)

    fun addWater(action: WaterAction) {
        viewModelScope.launch { repository.addWater(action.amountMl) }
    }

    fun reset() {
        viewModelScope.launch { repository.reset() }
    }

    fun saveSettings(name: String, goalMl: Int, darkTheme: Boolean) {
        if (goalMl <= 0) return
        viewModelScope.launch { repository.saveSettings(name, goalMl, darkTheme) }
    }
}
