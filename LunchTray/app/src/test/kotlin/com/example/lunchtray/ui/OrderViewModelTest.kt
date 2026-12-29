package com.example.lunchtray.ui

import com.example.lunchtray.data.DataSource
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Логика заказа проверяется на JVM: сумма, состав и сброс.
 *
 * Ожидаемые суммы собираются из тех же цен DataSource, что и экран,
 * поэтому тест не разойдётся с меню при изменении цены.
 */
class OrderViewModelTest {

    private val viewModel = OrderViewModel()
    private val salmon = DataSource.entrees.first()
    private val rice = DataSource.sideDishes.first()
    private val ketchup = DataSource.accompaniments.first()

    @Test
    fun initialState_isEmptyWithZeroTotal() {
        val state = viewModel.uiState.value
        assertTrue(state.isEmpty)
        assertEquals(0.0, state.total, 0.001)
    }

    @Test
    fun setEntree_storesItemAndAddsPrice() {
        viewModel.setEntree(salmon)

        val state = viewModel.uiState.value
        assertEquals(salmon, state.entree)
        assertEquals(8.99, state.total, 0.001)
    }

    @Test
    fun setAllItems_sumsThreePrices() {
        viewModel.setEntree(salmon)
        viewModel.setSideDish(rice)
        viewModel.setAccompaniment(ketchup)

        // 8.99 + 2.99 + 0.99
        assertEquals(12.97, viewModel.uiState.value.total, 0.001)
    }

    @Test
    fun replacingEntree_keepsOtherItems() {
        viewModel.setEntree(salmon)
        viewModel.setEntree(DataSource.entrees.last())

        val state = viewModel.uiState.value
        assertEquals(DataSource.entrees.last(), state.entree)
        assertNull(state.sideDish)
    }

    @Test
    fun resetOrder_clearsAllSelections() {
        viewModel.setEntree(salmon)
        viewModel.setSideDish(rice)
        viewModel.setAccompaniment(ketchup)

        viewModel.resetOrder()

        val state = viewModel.uiState.value
        assertTrue(state.isEmpty)
        assertNull(state.entree)
        assertNull(state.sideDish)
        assertNull(state.accompaniment)
        assertEquals(0.0, state.total, 0.001)
    }
}
