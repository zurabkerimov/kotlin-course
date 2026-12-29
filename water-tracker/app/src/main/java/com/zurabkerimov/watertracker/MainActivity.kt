package com.zurabkerimov.watertracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.zurabkerimov.watertracker.data.WaterRepository
import com.zurabkerimov.watertracker.ui.navigation.AppNavHost
import com.zurabkerimov.watertracker.ui.viewModel.WaterViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: WaterViewModel by viewModels {
        viewModelFactory {
            initializer { WaterViewModel(WaterRepository(applicationContext)) }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { AppNavHost(viewModel) }
    }
}
