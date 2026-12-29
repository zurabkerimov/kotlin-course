package com.zurabkerimov.watertracker.ui.navigation

import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.zurabkerimov.watertracker.ui.WaterTheme
import com.zurabkerimov.watertracker.ui.screens.DetailsScreen
import com.zurabkerimov.watertracker.ui.screens.HomeScreen
import com.zurabkerimov.watertracker.ui.screens.SettingsScreen
import com.zurabkerimov.watertracker.ui.viewModel.WaterViewModel
import com.zurabkerimov.watertracker.util.shareWater
import kotlinx.serialization.Serializable

@Serializable
private data object Home

@Serializable
private data class Details(val id: Int)

@Serializable
private data object Settings

@Composable
fun AppNavHost(viewModel: WaterViewModel) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val state = uiState ?: return
    val context = LocalContext.current

    WaterTheme(state.water.darkTheme) {
        Scaffold { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = Home,
                modifier = Modifier.padding(innerPadding).imePadding()
            ) {
                composable<Home> {
                    HomeScreen(
                        state = state,
                        onAdd = viewModel::addWater,
                        onReset = viewModel::reset,
                        onDetails = { id -> navController.navigate(Details(id)) },
                        onSettings = { navController.navigate(Settings) }
                    )
                }
                composable<Details> { entry ->
                    val id = entry.toRoute<Details>().id
                    val action = state.actions.first { it.id == id }
                    DetailsScreen(
                        action = action,
                        goalMl = state.water.goalMl,
                        onShare = { shareWater(context, action, state.water.goalMl) },
                        onBack = { navController.popBackStack() }
                    )
                }
                composable<Settings> {
                    SettingsScreen(
                        water = state.water,
                        onSave = { name, goal, darkTheme ->
                            viewModel.saveSettings(name, goal, darkTheme)
                            navController.popBackStack()
                        },
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}
