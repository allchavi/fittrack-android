package ru.fittrack.presentation

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.*
import ru.fittrack.domain.TodoItem

@Composable
fun WorkoutNav(model: WorkoutModel, width: WindowWidthSizeClass) {
    val nav = rememberNavController()
    val wide = when (width) {
        WindowWidthSizeClass.Compact -> false
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> true
        else -> false
    }
    Surface(Modifier.fillMaxSize(), color = Ink, contentColor = Palette.onBackground) {
        Column(Modifier.padding(horizontal = 20.dp)) {
            val route = nav.currentBackStackEntryAsState().value?.destination?.route
            Row(Modifier.fillMaxWidth().height(58.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("FITTRACK  /  01", color = Lime, style = FitType.titleLarge)
                Spacer(Modifier.weight(1f))
                if (route != "Home") TextButton(onClick = { nav.popBackStack() }) { Text("Назад") }
            }
            NavHost(nav, startDestination = "Home") {
                composable("Home") {
                    Plan(model, wide, null) { nav.navigate(it) }
                }
                composable("Details/{id}") { entry ->
                    val task = model.tasks.first { it.id.toString() == entry.arguments?.getString("id") }
                    if (wide) Plan(model, true, task) {
                        nav.navigate(it) { popUpTo("Home") }
                    } else Instruction(task)
                }
                composable("Catalog") { Catalog() }
                composable("Counter") { Counter(model) }
            }
        }
    }
}

@Composable
fun Plan(model: WorkoutModel, wide: Boolean, selected: TodoItem?, open: (String) -> Unit) {
    val done = model.tasks.count { it.isCompleted }
    Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Моя тренировка", style = FitType.headlineLarge)
            Text("Всё тело   /   Выполнено $done из ${model.tasks.size}", color = Lime)
            LinearProgressIndicator(progress = { done.toFloat() / model.tasks.size }, modifier = Modifier.fillMaxWidth())
            model.tasks.forEach { task ->
                Card(colors = CardDefaults.cardColors(containerColor = Graphite)) {
                    Row(Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(task.isCompleted, { model.mark(task.id) }, Modifier.testTag("check${task.id}"))
                        Column(Modifier.weight(1f).clickable { open("Details/${task.id}") }.padding(8.dp)) {
                            Text(task.title, style = FitType.titleLarge)
                            Text(task.dose, style = FitType.bodyMedium, color = Palette.onSurfaceVariant)
                        }
                        Text("›  ", color = Lime, fontSize = 26.sp)
                    }
                }
            }
            Button({ open("Counter") }, Modifier.fillMaxWidth().height(52.dp)) { Text("Счётчик подходов") }
            OutlinedButton({ open("Catalog") }, Modifier.fillMaxWidth().height(52.dp)) { Text("Упражнения") }
        }
        if (wide) Box(Modifier.weight(1f)) { Instruction(selected ?: model.tasks.first()) }
    }
}

@Composable
fun Instruction(task: TodoItem) {
    Column(Modifier.verticalScroll(rememberScrollState()).padding(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("ТЕХНИКА  /  0${task.id}", color = Lime)
        Text(task.title, style = FitType.headlineLarge)
        Text(task.dose, color = Lime)
        Card { Text(task.detail, Modifier.padding(22.dp), style = FitType.bodyLarge) }
    }
}

@Composable
fun Counter(model: WorkoutModel) {
    Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Подходы", style = FitType.headlineLarge)
        Text(model.sets.toString(), color = Lime, style = FitType.headlineLarge.copy(fontSize = 90.sp, lineHeight = 110.sp))
        Button({ model.count(model.sets + 1) }, Modifier.fillMaxWidth().height(52.dp)) { Text("+1 подход") }
        TextButton({ model.count(0) }) { Text("Сбросить") }
    }
}
