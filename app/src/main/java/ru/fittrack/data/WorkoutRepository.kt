package ru.fittrack.data

import com.google.gson.Gson
import ru.fittrack.domain.TodoItem
import ru.fittrack.domain.TodoRepository

class WorkoutRepository(json: String) : TodoRepository {
    private var tasks = Gson()
        .fromJson(json, Array<TodoItem>::class.java).toList()

    init {
        require(tasks.distinctBy { it.id }.size == tasks.size)
    }

    override fun getTodos() = tasks

    override fun toggleTodo(id: Int) {
        tasks = tasks.map { task ->
            if (task.id == id) task.copy(isCompleted = !task.isCompleted)
            else task
        }
    }
}
