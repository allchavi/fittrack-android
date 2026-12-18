package ru.fittrack

import android.graphics.Bitmap
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Rule
import org.junit.Test
import java.io.File

class WorkoutUiTest {
    @get:Rule val ui = createAndroidComposeRule<MainActivity>()

    @Test fun threeTitles() {
        listOf("Разминка", "Приседания", "Планка").forEach {
            ui.onAllNodesWithText(it).onFirst().assertExists()
        }
        shot("home")
    }

    @Test fun checkbox() {
        ui.onNodeWithTag("check1").assertIsOff().performClick().assertIsOn()
        ui.onNodeWithText("Всё тело   /   Выполнено 1 из 3").assertExists()
        shot("done")
    }

    @Test fun roundTrip() {
        ui.onAllNodesWithText("Приседания").onFirst().performClick()
        ui.onNodeWithText("ТЕХНИКА  /  02").assertExists()
        if (InstrumentationRegistry.getArguments().getString("wide") == "true") {
            ui.onNodeWithTag("check1").assertIsDisplayed()
            ui.onNodeWithText("ТЕХНИКА  /  02").assertIsDisplayed()
        }
        shot("detail")
        ui.onNodeWithText("Назад").performClick()
        ui.onNodeWithTag("check1").assertExists()
    }

    @Test fun catalogScroll() {
        ui.onNodeWithText("Упражнения").performScrollTo().performClick()
        ui.onNodeWithTag("catalog").assertExists()
        shot("start")
        ui.onNodeWithTag("catalog").performScrollToIndex(8)
        ui.onNodeWithText("Прыжки").assertIsDisplayed()
        shot("end")
    }

    @Test fun savedCounter() {
        ui.onNodeWithText("Счётчик подходов").performScrollTo().performClick()
        ui.onNodeWithText("0").assertExists()
        shot("zero")
        repeat(3) { ui.onNodeWithText("+1 подход").performClick() }
        ui.activityRule.scenario.recreate()
        ui.onNodeWithText("3").assertIsDisplayed()
        shot("three")
    }

    private fun shot(name: String) {
        ui.waitForIdle()
        Thread.sleep(500)
        val inst = InstrumentationRegistry.getInstrumentation()
        val image = inst.uiAutomation.takeScreenshot()
        val dir = inst.targetContext.getExternalFilesDir(null)
        File(dir, "$name.png").outputStream().use {
            image.compress(Bitmap.CompressFormat.PNG, 100, it)
        }
    }
}
