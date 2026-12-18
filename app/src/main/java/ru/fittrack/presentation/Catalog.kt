package ru.fittrack.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import ru.fittrack.R

data class Exercise(val title: String, val description: String, val image: Int)

val exercises = listOf(
    Exercise("Приседания", "Отводите таз назад, сохраняйте опору на всю стопу.", R.drawable.squat),
    Exercise("Планка", "Удерживайте прямую линию от плеч до пяток.", R.drawable.plank),
    Exercise("Выпады", "Шагните вперёд и плавно согните обе ноги.", R.drawable.lunge),
    Exercise("Отжимания", "Согните руки и опустите грудь к полу.", R.drawable.push),
    Exercise("Боковая планка", "Поднимите таз, опираясь на предплечье.", R.drawable.side),
    Exercise("Ягодичный мост", "Лёжа на спине, поднимите таз и сделайте паузу.", R.drawable.bridge),
    Exercise("Наклоны", "Отведите таз назад, сохраняя спину ровной.", R.drawable.bend),
    Exercise("Подъём коленей", "Поочерёдно поднимайте колени до уровня таза.", R.drawable.knee),
    Exercise("Прыжки", "Разведите ноги и поднимите руки над головой.", R.drawable.jump)
)

@Composable
fun Catalog() {
    LazyColumn(Modifier.testTag("catalog"), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        items(exercises) { exercise ->
            Card {
                Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Image(painterResource(exercise.image), null, Modifier.size(82.dp))
                    Column(Modifier.padding(start = 16.dp)) {
                        Text(exercise.title, style = FitType.titleLarge, color = Lime)
                        Spacer(Modifier.height(6.dp))
                        Text(exercise.description, style = FitType.bodyMedium)
                    }
                }
            }
        }
    }
}
