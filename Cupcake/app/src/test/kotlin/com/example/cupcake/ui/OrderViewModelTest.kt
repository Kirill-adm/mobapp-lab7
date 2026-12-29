package com.example.cupcake.ui

import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Логика заказа проверяется на JVM без эмулятора.
 *
 * Ожидаемая цена собирается тем же NumberFormat, поэтому тест не зависит
 * от валюты и локали устройства.
 */
class OrderViewModelTest {

    private val viewModel = OrderViewModel()

    private fun expectedPrice(value: Double): String =
        NumberFormat.getCurrencyInstance().format(value)

    @Test
    fun setQuantity_updatesQuantityAndPrice() {
        viewModel.setQuantity(6)

        val state = viewModel.uiState.value
        assertEquals(6, state.quantity)
        assertEquals(expectedPrice(15.0), state.price)
    }

    @Test
    fun calculatePrice_twelveCupcakes_isTwentySeven() {
        // 12 * 2.00 + 3.00 самовывоз
        assertEquals(expectedPrice(27.0), viewModel.calculatePrice(quantity = 12))
    }

    @Test
    fun calculatePrice_zeroCupcakes_isOnlyPickupFee() {
        // Граница: заказ без кексов остаётся только с доплатой за самовывоз.
        assertEquals(expectedPrice(3.0), viewModel.calculatePrice(quantity = 0))
    }

    @Test
    fun setFlavorAndDate_areStored() {
        viewModel.setFlavor("Шоколад")
        viewModel.setDate("Wed, 22 Dec")

        val state = viewModel.uiState.value
        assertEquals("Шоколад", state.flavor)
        assertEquals("Wed, 22 Dec", state.date)
    }

    @Test
    fun pickupOptions_containsFourDatesStartingToday() {
        val options = viewModel.uiState.value.pickupOptions
        val formatter = SimpleDateFormat("EEE, d MMM", Locale.getDefault())
        val today = formatter.format(Calendar.getInstance().time)

        assertEquals(4, options.size)
        assertEquals(today, options.first())
    }

    @Test
    fun resetOrder_clearsSelectionAndRebuildsDates() {
        viewModel.setQuantity(12)
        viewModel.setFlavor("Ваниль")
        viewModel.setDate("Mon, 21 Dec")

        viewModel.resetOrder()

        val state = viewModel.uiState.value
        assertEquals(0, state.quantity)
        assertTrue(state.flavor.isEmpty())
        assertTrue(state.date.isEmpty())
        assertTrue(state.price.isEmpty())
        assertEquals(4, state.pickupOptions.size)
    }
}
