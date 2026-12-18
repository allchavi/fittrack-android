package ru.fittrack.presentation

import androidx.compose.runtime.*
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import ru.fittrack.domain.*

class WorkoutModel(
    repository: TodoRepository,
    private val saved: SavedStateHandle
) : ViewModel() {
    private val read = GetTodosUseCase(repository)
    private val toggle = ToggleTodoUseCase(repository)

    var tasks by mutableStateOf(read())
        private set

    fun mark(id: Int) {
        toggle(id)
        tasks = read()
    }

    var sets by mutableIntStateOf(saved["sets"] ?: 0)
        private set

    fun count(value: Int) {
        sets = value
        saved["sets"] = value
    }
}
