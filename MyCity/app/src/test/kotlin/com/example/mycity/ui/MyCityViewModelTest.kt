package com.example.mycity.ui

import com.example.mycity.data.CategoryIds
import com.example.mycity.data.LocalPlacesDataProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Проверка каталога и избранного без эмулятора.
 *
 * Отдельно проверяется требование методички: в каждой категории
 * от трёх до пяти мест.
 */
class MyCityViewModelTest {

    private val viewModel = MyCityViewModel()

    @Test
    fun initialState_hasFiveCategoriesAndTwentyPlaces() {
        val state = viewModel.uiState.value
        assertEquals(5, state.categories.size)
        assertEquals(20, state.places.size)
        assertTrue(state.favoritePlaceIds.isEmpty())
    }

    @Test
    fun everyCategory_hasThreeToFivePlaces() {
        viewModel.uiState.value.categories.forEach { category ->
            val count = viewModel.placesFor(category.id).size
            assertTrue("категория ${category.id}: $count", count in 3..5)
        }
    }

    @Test
    fun requiredCategories_arePresent() {
        val ids = viewModel.uiState.value.categories.map { it.id }
        listOf(
            CategoryIds.Restaurants,
            CategoryIds.Parks,
            CategoryIds.Coffee,
            CategoryIds.Cinemas,
            CategoryIds.Malls
        ).forEach { required ->
            assertTrue("нет категории $required", required in ids)
        }
    }

    @Test
    fun placesFor_returnsOnlyRequestedCategory() {
        val places = viewModel.placesFor(CategoryIds.Parks)
        assertEquals(4, places.size)
        assertTrue(places.all { it.categoryId == CategoryIds.Parks })
    }

    @Test
    fun findPlace_returnsPlaceById() {
        val expected = LocalPlacesDataProvider.places.first()
        assertEquals(expected, viewModel.findPlace(expected.id))
        assertNull(viewModel.findPlace("unknown"))
    }

    @Test
    fun toggleFavorite_addsPlace() {
        val placeId = LocalPlacesDataProvider.places.first().id
        viewModel.toggleFavorite(placeId)

        assertTrue(placeId in viewModel.uiState.value.favoritePlaceIds)
    }

    @Test
    fun toggleFavorite_twice_removesPlace() {
        val placeId = LocalPlacesDataProvider.places.first().id
        viewModel.toggleFavorite(placeId)
        viewModel.toggleFavorite(placeId)

        assertFalse(placeId in viewModel.uiState.value.favoritePlaceIds)
        assertTrue(viewModel.uiState.value.favoritePlaceIds.isEmpty())
    }

    @Test
    fun toggleFavorite_differentPlaces_addsBoth() {
        val places = LocalPlacesDataProvider.places.take(2).map { it.id }
        places.forEach { id -> viewModel.toggleFavorite(id) }

        assertEquals(2, viewModel.uiState.value.favoritePlaceIds.size)
    }
}
