package com.example.mycity.ui

import androidx.lifecycle.ViewModel
import com.example.mycity.data.Category
import com.example.mycity.data.Place
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Единственный источник правды каталога и избранного.
 *
 * Наружу отдаётся неизменяемый StateFlow: UI читает состояние,
 * но не может его подменить, поэтому поток данных остаётся односторонним.
 */
class MyCityViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MyCityUiState())
    val uiState: StateFlow<MyCityUiState> = _uiState.asStateFlow()

    /**
     * Добавляет место в избранное или убирает его оттуда.
     *
     * Набор, а не список: повторное нажатие не создаёт дубликатов,
     * а проверка «в избранном ли» не требует перебора.
     */
    fun toggleFavorite(placeId: String) {
        _uiState.update { currentState ->
            val favorites = currentState.favoritePlaceIds
            val updated = if (placeId in favorites) {
                favorites - placeId
            } else {
                favorites + placeId
            }
            currentState.copy(favoritePlaceIds = updated)
        }
    }

    fun findCategory(categoryId: String): Category? =
        _uiState.value.categories.firstOrNull { it.id == categoryId }

    fun findPlace(placeId: String): Place? =
        _uiState.value.places.firstOrNull { it.id == placeId }

    /** Места выбранной категории: список неизменяем, поэтому безопасен для UI. */
    fun placesFor(categoryId: String): List<Place> =
        _uiState.value.places.filter { it.categoryId == categoryId }
}
