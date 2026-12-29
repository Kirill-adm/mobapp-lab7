package com.example.mycity.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mycity.R
import com.example.mycity.data.Category
import com.example.mycity.data.Place

/**
 * Маршруты приложения.
 *
 * Идентификаторы категории и места передаются аргументами маршрута,
 * а не через глобальные переменные: граф навигации сам хранит их
 * в back stack, поэтому после поворота экрана данные не теряются.
 */
object MyCityRoutes {
    const val Categories = "categories"
    const val Places = "places/{categoryId}"
    const val PlaceDetails = "place/{placeId}"

    const val KeyCategoryId = "categoryId"
    const val KeyPlaceId = "placeId"

    fun placesRoute(categoryId: String): String = "places/$categoryId"

    fun placeDetailsRoute(placeId: String): String = "place/$placeId"
}

/**
 * Корень приложения: общий AppBar с заголовком текущего экрана,
 * кнопка «Назад» и NavHost с тремя маршрутами.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCityApp(
    viewModel: MyCityViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val uiState by viewModel.uiState.collectAsState()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    // Заголовок зависит от маршрута: у списка мест это название категории,
    // у карточки — название места.
    val title: String = when (currentRoute) {
        MyCityRoutes.Places -> {
            val categoryId = backStackEntry?.arguments?.getString(MyCityRoutes.KeyCategoryId)
            val category = viewModel.findCategory(categoryId.orEmpty())
            category?.let { resolved -> stringResource(resolved.title) }
                ?: stringResource(R.string.categories_title)
        }

        MyCityRoutes.PlaceDetails -> {
            val placeId = backStackEntry?.arguments?.getString(MyCityRoutes.KeyPlaceId)
            viewModel.findPlace(placeId.orEmpty())?.name
                ?: stringResource(R.string.place_details_title)
        }

        else -> stringResource(R.string.categories_title)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = title) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                navigationIcon = {
                    if (navController.previousBackStackEntry != null) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(R.string.back_button)
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = MyCityRoutes.Categories,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            composable(route = MyCityRoutes.Categories) {
                CategoriesScreen(
                    categories = uiState.categories,
                    places = uiState.places,
                    onCategoryClicked = { category: Category ->
                        navController.navigate(MyCityRoutes.placesRoute(category.id))
                    }
                )
            }
            composable(
                route = MyCityRoutes.Places,
                arguments = listOf(
                    navArgument(MyCityRoutes.KeyCategoryId) { type = NavType.StringType }
                )
            ) { entry ->
                val categoryId = entry.arguments?.getString(MyCityRoutes.KeyCategoryId).orEmpty()
                PlacesScreen(
                    category = viewModel.findCategory(categoryId),
                    places = viewModel.placesFor(categoryId),
                    favoritePlaceIds = uiState.favoritePlaceIds,
                    onPlaceClicked = { place: Place ->
                        navController.navigate(MyCityRoutes.placeDetailsRoute(place.id))
                    },
                    onFavoriteToggle = { place -> viewModel.toggleFavorite(place.id) }
                )
            }
            composable(
                route = MyCityRoutes.PlaceDetails,
                arguments = listOf(
                    navArgument(MyCityRoutes.KeyPlaceId) { type = NavType.StringType }
                )
            ) { entry ->
                val placeId = entry.arguments?.getString(MyCityRoutes.KeyPlaceId).orEmpty()
                PlaceDetailsScreen(
                    place = viewModel.findPlace(placeId),
                    isFavorite = placeId in uiState.favoritePlaceIds,
                    onFavoriteToggle = { place -> viewModel.toggleFavorite(place.id) }
                )
            }
        }
    }
}
