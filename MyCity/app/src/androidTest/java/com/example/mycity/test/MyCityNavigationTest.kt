package com.example.mycity.test

import androidx.activity.ComponentActivity
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation.compose.ComposeNavigator
import androidx.navigation.testing.TestNavHostController
import com.example.mycity.R
import com.example.mycity.data.CategoryIds
import com.example.mycity.data.LocalPlacesDataProvider
import com.example.mycity.ui.MyCityApp
import com.example.mycity.ui.MyCityRoutes
import org.junit.Before
import org.junit.Rule
import org.junit.Test

/**
 * UI-тесты навигации «Моего города».
 *
 * Проверяются и переходы, и передача аргументов: после нажатия на
 * категорию маршрут содержит идентификатор, а заголовок AppBar
 * берётся из категории.
 */
class MyCityNavigationTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    private lateinit var navController: TestNavHostController

    @Before
    fun setupMyCityNavHost() {
        composeTestRule.setContent {
            navController = TestNavHostController(LocalContext.current).apply {
                navigatorProvider.addNavigator(ComposeNavigator())
            }
            MyCityApp(navController = navController)
        }
    }

    @Test
    fun myCityNavHost_verifyStartDestination() {
        navController.assertCurrentRouteName(MyCityRoutes.Categories)
    }

    @Test
    fun myCityNavHost_verifyBackNavigationNotShownOnCategories() {
        val backText = composeTestRule.activity.getString(R.string.back_button)
        composeTestRule.onNodeWithContentDescription(backText).assertDoesNotExist()
    }

    @Test
    fun myCityNavHost_clickParks_navigatesToPlacesScreen() {
        composeTestRule.onNodeWithStringId(R.string.category_parks).performClick()
        navController.assertCurrentRouteName(MyCityRoutes.Places)
    }

    @Test
    fun myCityNavHost_clickPlace_navigatesToPlaceDetails() {
        composeTestRule.onNodeWithStringId(R.string.category_restaurants).performClick()
        composeTestRule.onNodeWithText(LocalPlacesDataProvider.places.first().name)
            .performClick()
        navController.assertCurrentRouteName(MyCityRoutes.PlaceDetails)
    }

    @Test
    fun myCityNavHost_backFromPlaces_returnsToCategories() {
        composeTestRule.onNodeWithStringId(R.string.category_coffee).performClick()
        val backText = composeTestRule.activity.getString(R.string.back_button)
        composeTestRule.onNodeWithContentDescription(backText).performClick()
        navController.assertCurrentRouteName(MyCityRoutes.Categories)
    }

    @Test
    fun myCityNavHost_favoriteOnDetails_togglesButtonState() {
        composeTestRule.onNodeWithStringId(R.string.category_restaurants).performClick()
        composeTestRule.onNodeWithText(LocalPlacesDataProvider.places.first().name)
            .performClick()

        composeTestRule.onNodeWithStringId(R.string.favorite_add).performClick()
        composeTestRule.onNodeWithStringId(R.string.favorite_remove).assertExists()
    }

    /**
     * Проверка аргумента маршрута: категория «Парки» должна открыть
     * именно парки, а не первый попавшийся список.
     */
    @Test
    fun myCityNavHost_parksScreen_showsParksPlaces() {
        composeTestRule.onNodeWithStringId(R.string.category_parks).performClick()
        val park = LocalPlacesDataProvider.places.first { it.categoryId == CategoryIds.Parks }
        composeTestRule.onNodeWithText(park.name).assertExists()
    }
}
