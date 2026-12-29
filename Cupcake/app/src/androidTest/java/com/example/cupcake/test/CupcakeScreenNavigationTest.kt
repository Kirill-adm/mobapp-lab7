package com.example.cupcake.test

import androidx.activity.ComponentActivity
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.navigation.compose.ComposeNavigator
import androidx.navigation.testing.TestNavHostController
import com.example.cupcake.R
import com.example.cupcake.ui.CupcakeApp
import com.example.cupcake.ui.CupcakeScreen
import org.junit.Before
import org.junit.Rule
import org.junit.Test

/**
 * UI-тесты навигации Cupcake.
 *
 * В приложении используется собственный NavHostController, поэтому тест
 * подставляет TestNavHostController: он видит тот же back stack и позволяет
 * проверять маршрут после каждого действия.
 */
class CupcakeScreenNavigationTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    private lateinit var navController: TestNavHostController

    @Before
    fun setupCupcakeNavHost() {
        composeTestRule.setContent {
            navController = TestNavHostController(LocalContext.current).apply {
                navigatorProvider.addNavigator(ComposeNavigator())
            }
            CupcakeApp(navController = navController)
        }
    }

    @Test
    fun cupcakeNavHost_verifyStartDestination() {
        navController.assertCurrentRouteName(CupcakeScreen.Start.name)
    }

    @Test
    fun cupcakeNavHost_verifyBackNavigationNotShownOnStartOrderScreen() {
        val backText = composeTestRule.activity.getString(R.string.back_button)
        composeTestRule.onNodeWithContentDescription(backText).assertDoesNotExist()
    }

    @Test
    fun cupcakeNavHost_clickOneCupcake_navigatesToSelectFlavorScreen() {
        composeTestRule.onNodeWithStringId(R.string.one_cupcake).performClick()
        navController.assertCurrentRouteName(CupcakeScreen.Flavor.name)
    }

    @Test
    fun cupcakeNavHost_clickNextWithoutSelection_keepsNextDisabled() {
        navigateToFlavorScreen()
        composeTestRule.onNodeWithStringId(R.string.next).assertIsNotEnabled()
    }

    @Test
    fun cupcakeNavHost_selectChocolate_navigatesToPickupScreen() {
        navigateToPickupScreen()
        navController.assertCurrentRouteName(CupcakeScreen.Pickup.name)
    }

    @Test
    fun cupcakeNavHost_selectPickupDate_navigatesToSummaryScreen() {
        navigateToSummaryScreen()
        navController.assertCurrentRouteName(CupcakeScreen.Summary.name)
    }

    @Test
    fun cupcakeNavHost_backFromFlavor_returnsToStartOrderScreen() {
        navigateToFlavorScreen()
        pressBack()
        navController.assertCurrentRouteName(CupcakeScreen.Start.name)
    }

    @Test
    fun cupcakeNavHost_backFromPickup_returnsToFlavorScreen() {
        navigateToPickupScreen()
        pressBack()
        navController.assertCurrentRouteName(CupcakeScreen.Flavor.name)
    }

    @Test
    fun cupcakeNavHost_backFromSummary_returnsToPickupScreen() {
        navigateToSummaryScreen()
        pressBack()
        navController.assertCurrentRouteName(CupcakeScreen.Pickup.name)
    }

    @Test
    fun cupcakeNavHost_cancelOnFlavor_returnsToStartOrderScreen() {
        navigateToFlavorScreen()
        composeTestRule.onNodeWithStringId(R.string.cancel).performClick()
        navController.assertCurrentRouteName(CupcakeScreen.Start.name)
    }

    @Test
    fun cupcakeNavHost_cancelOnPickup_returnsToStartOrderScreen() {
        navigateToPickupScreen()
        composeTestRule.onNodeWithStringId(R.string.cancel).performClick()
        navController.assertCurrentRouteName(CupcakeScreen.Start.name)
    }

    @Test
    fun cupcakeNavHost_cancelOnSummary_returnsToStartOrderScreen() {
        navigateToSummaryScreen()
        composeTestRule.onNodeWithStringId(R.string.cancel).performClick()
        navController.assertCurrentRouteName(CupcakeScreen.Start.name)
    }

    /**
     * Подготовка UI до экрана вкусов: выбор одного кекса.
     *
     * Кнопка «Далее» на этом экране ещё недоступна — сначала нужен вкус.
     */
    private fun navigateToFlavorScreen() {
        composeTestRule.onNodeWithStringId(R.string.one_cupcake).performClick()
    }

    private fun selectChocolate() {
        composeTestRule.onNodeWithStringId(R.string.chocolate).performClick()
    }

    private fun pressNext() {
        composeTestRule.onNodeWithStringId(R.string.next).performClick()
    }

    private fun navigateToPickupScreen() {
        navigateToFlavorScreen()
        selectChocolate()
        pressNext()
    }

    /**
     * Дата формируется во ViewModel и зависит от текущего дня, поэтому
     * её нельзя найти по строковому ресурсу — выбираю первый пункт по тегу.
     */
    private fun selectFirstPickupDate() {
        composeTestRule.onNodeWithTag("option_0").performClick()
    }

    private fun navigateToSummaryScreen() {
        navigateToPickupScreen()
        selectFirstPickupDate()
        pressNext()
    }

    private fun pressBack() {
        val backText = composeTestRule.activity.getString(R.string.back_button)
        composeTestRule.onNodeWithContentDescription(backText).performClick()
    }
}
