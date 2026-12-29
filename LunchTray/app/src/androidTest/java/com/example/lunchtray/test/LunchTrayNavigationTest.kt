package com.example.lunchtray.test

import androidx.activity.ComponentActivity
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performClick
import androidx.navigation.compose.ComposeNavigator
import androidx.navigation.testing.TestNavHostController
import com.example.lunchtray.R
import com.example.lunchtray.data.DataSource
import com.example.lunchtray.ui.LunchTrayApp
import com.example.lunchtray.ui.LunchTrayScreen
import org.junit.Before
import org.junit.Rule
import org.junit.Test

/**
 * UI-тесты маршрутов Lunch Tray.
 *
 * TestNavHostController видит тот же back stack, что и приложение,
 * поэтому после каждого нажатия можно проверить текущий маршрут.
 */
class LunchTrayNavigationTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    private lateinit var navController: TestNavHostController

    @Before
    fun setupLunchTrayNavHost() {
        composeTestRule.setContent {
            navController = TestNavHostController(LocalContext.current).apply {
                navigatorProvider.addNavigator(ComposeNavigator())
            }
            LunchTrayApp(navController = navController)
        }
    }

    @Test
    fun lunchTrayNavHost_verifyStartDestination() {
        navController.assertCurrentRouteName(LunchTrayScreen.Start.name)
    }

    @Test
    fun lunchTrayNavHost_verifyBackNavigationNotShownOnStartScreen() {
        val backText = composeTestRule.activity.getString(R.string.back_button)
        composeTestRule.onNodeWithContentDescription(backText).assertDoesNotExist()
    }

    @Test
    fun lunchTrayNavHost_startOrder_navigatesToEntreeScreen() {
        composeTestRule.onNodeWithStringId(R.string.start_order).performClick()
        navController.assertCurrentRouteName(LunchTrayScreen.Entree.name)
    }

    @Test
    fun lunchTrayNavHost_nextWithoutSelection_keepsNextDisabled() {
        composeTestRule.onNodeWithStringId(R.string.start_order).performClick()
        composeTestRule.onNodeWithStringId(R.string.next).assertIsNotEnabled()
    }

    @Test
    fun lunchTrayNavHost_selectEntreeAndNext_navigatesToSideDishScreen() {
        navigateToEntreeScreen()
        selectEntree()
        pressNext()
        navController.assertCurrentRouteName(LunchTrayScreen.SideDish.name)
    }

    @Test
    fun lunchTrayNavHost_completeOrder_navigatesToCheckoutScreen() {
        navigateToCheckoutScreen()
        navController.assertCurrentRouteName(LunchTrayScreen.Checkout.name)
    }

    @Test
    fun lunchTrayNavHost_backFromEntree_returnsToStartScreen() {
        navigateToEntreeScreen()
        pressBack()
        navController.assertCurrentRouteName(LunchTrayScreen.Start.name)
    }

    @Test
    fun lunchTrayNavHost_cancelOnEntree_returnsToStartScreen() {
        navigateToEntreeScreen()
        composeTestRule.onNodeWithStringId(R.string.cancel).performClick()
        navController.assertCurrentRouteName(LunchTrayScreen.Start.name)
    }

    @Test
    fun lunchTrayNavHost_sendOnCheckout_returnsToStartScreen() {
        navigateToCheckoutScreen()
        composeTestRule.onNodeWithStringId(R.string.send).performClick()
        navController.assertCurrentRouteName(LunchTrayScreen.Start.name)
    }

    private fun navigateToEntreeScreen() {
        composeTestRule.onNodeWithStringId(R.string.start_order).performClick()
    }

    private fun selectEntree() {
        composeTestRule.onNodeWithStringId(DataSource.entrees.first().nameRes).performClick()
    }

    private fun pressNext() {
        composeTestRule.onNodeWithStringId(R.string.next).performClick()
    }

    private fun navigateToCheckoutScreen() {
        navigateToEntreeScreen()
        selectEntree()
        pressNext()
        composeTestRule.onNodeWithStringId(DataSource.sideDishes.first().nameRes).performClick()
        pressNext()
        composeTestRule.onNodeWithStringId(DataSource.accompaniments.first().nameRes).performClick()
        pressNext()
    }

    private fun pressBack() {
        val backText = composeTestRule.activity.getString(R.string.back_button)
        composeTestRule.onNodeWithContentDescription(backText).performClick()
    }
}
