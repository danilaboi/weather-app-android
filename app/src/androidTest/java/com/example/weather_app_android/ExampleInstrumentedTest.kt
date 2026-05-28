package com.example.weather_app_android

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ComposeUITest {

    // Запускаем сразу всю MainActivity, чтобы ViewModel и тема подтянулись сами
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun weatherScreen_showsSearchButton() {
        // Проверяем, что интерфейс успешно загрузился и кнопка поиска существует
        composeTestRule.onNodeWithText("Узнать погоду").assertExists()
    }
}