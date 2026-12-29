package com.example.mycity.ui

import com.example.mycity.data.Category
import com.example.mycity.data.LocalPlacesDataProvider
import com.example.mycity.data.Place

/**
 * Состояние приложения целиком.
 *
 * Избранное — единственная часть, которая меняется действиями
 * пользователя; каталог неизменен и служит справочником.
 */
data class MyCityUiState(
    val categories: List<Category> = LocalPlacesDataProvider.categories,
    val places: List<Place> = LocalPlacesDataProvider.places,
    val favoritePlaceIds: Set<String> = emptySet()
)
