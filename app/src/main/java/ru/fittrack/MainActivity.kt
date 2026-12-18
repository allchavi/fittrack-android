package ru.fittrack

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.windowsizeclass.*
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import ru.fittrack.data.WorkoutRepository
import ru.fittrack.presentation.*

class MainActivity : ComponentActivity() {
    private val model by viewModels<WorkoutModel> {
        viewModelFactory {
            initializer {
                val json = assets.open("todos.json").bufferedReader().use { it.readText() }
                WorkoutModel(WorkoutRepository(json), createSavedStateHandle())
            }
        }
    }

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        setContent {
            val width = calculateWindowSizeClass(this).widthSizeClass
            FitTheme { WorkoutNav(model, width) }
        }
    }

    override fun onStart() { super.onStart(); Log.d(TAG, "onStart") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume") }
    override fun onPause() { Log.d(TAG, "onPause"); super.onPause() }
    override fun onStop() { Log.d(TAG, "onStop"); super.onStop() }
    override fun onDestroy() { Log.d(TAG, "onDestroy"); super.onDestroy() }

    companion object { const val TAG = "FitLifecycle" }
}
