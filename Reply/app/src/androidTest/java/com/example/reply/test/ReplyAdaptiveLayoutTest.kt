package com.example.reply.test

import androidx.activity.ComponentActivity
import androidx.annotation.StringRes
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.reply.R
import com.example.reply.ui.ReplyApp
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * UI-тесты адаптивных раскладок Reply.
 *
 * Класс ширины передаётся в ReplyApp параметром, а правило выбора
 * раскладки (navigationTypeFor / contentTypeFor) уже покрыто
 * unit-тестами. Здесь проверяется то, что видит пользователь: какой
 * элемент навигации на экране, видна ли панель письма и как меняется
 * экран после нажатия на письмо.
 *
 * Размер окна эмулятора при этом не меняется: подставляются три
 * константы WindowWidthSizeClass, поэтому тесты работают на любом
 * устройстве одинаково.
 */
@RunWith(AndroidJUnit4::class)
class ReplyAdaptiveLayoutTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    /** Показывает приложение с заданным классом ширины. */
    private fun showApp(windowSize: WindowWidthSizeClass) {
        composeTestRule.setContent {
            ReplyApp(windowSize = windowSize)
        }
    }

    /**
     * Теги навигационных элементов заданы строками ресурсов,
     * поэтому в тесте они берутся из тех же ресурсов, а не дублируются.
     */
    private fun tag(@StringRes id: Int): String = composeTestRule.activity.getString(id)

    @Test
    fun compactWidth_showsBottomNavigationOnly() {
        showApp(WindowWidthSizeClass.Compact)

        composeTestRule.onNodeWithTag(tag(R.string.bottom_navigation)).assertExists()
        composeTestRule.onNodeWithTag(tag(R.string.navigation_rail)).assertDoesNotExist()
        composeTestRule.onNodeWithTag(tag(R.string.navigation_drawer)).assertDoesNotExist()
    }

    @Test
    fun mediumWidth_showsRailOnly() {
        showApp(WindowWidthSizeClass.Medium)

        composeTestRule.onNodeWithTag(tag(R.string.navigation_rail)).assertExists()
        composeTestRule.onNodeWithTag(tag(R.string.bottom_navigation)).assertDoesNotExist()
        composeTestRule.onNodeWithTag(tag(R.string.navigation_drawer)).assertDoesNotExist()
    }

    /**
     * На широком экране письмо показывается сразу: пользователю не нужно
     * ничего нажимать, потому что в состоянии уже выбран первый элемент.
     */
    @Test
    fun expandedWidth_showsDrawerAndEmailPaneImmediately() {
        showApp(WindowWidthSizeClass.Expanded)

        composeTestRule.onNodeWithTag(tag(R.string.navigation_drawer)).assertExists()
        composeTestRule.onNodeWithTag(tag(R.string.details_screen)).assertIsDisplayed()
    }

    /**
     * Телефон: нажатие на письмо заменяет список экраном письма,
     * а нижняя панель навигации исчезает вместе со списком.
     */
    @Test
    fun compactWidth_clickEmail_opensDetailsScreen() {
        showApp(WindowWidthSizeClass.Compact)

        val subject = composeTestRule.activity.getString(R.string.subject_package)
        composeTestRule.onNodeWithText(subject).performClick()

        composeTestRule.onNodeWithTag(tag(R.string.details_screen)).assertIsDisplayed()
        composeTestRule.onNodeWithTag(tag(R.string.bottom_navigation)).assertDoesNotExist()
    }
}
