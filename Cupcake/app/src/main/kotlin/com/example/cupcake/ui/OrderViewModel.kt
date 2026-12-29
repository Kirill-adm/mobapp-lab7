package com.example.cupcake.ui

import androidx.annotation.VisibleForTesting
import androidx.lifecycle.ViewModel
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Хранит заказ между переходами по экранам и переживает пересоздание Activity.
 *
 * Наружу отдаётся только неизменяемый StateFlow, поэтому UI не может записать
 * состояние в обход методов ViewModel — поток данных остаётся односторонним.
 */
class OrderViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(OrderUiState(pickupOptions = pickupOptions()))

    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()

    /** Выбор количества сразу пересчитывает стоимость заказа. */
    fun setQuantity(numberCupcakes: Int) {
        _uiState.update { currentState ->
            currentState.copy(
                quantity = numberCupcakes,
                price = calculatePrice(quantity = numberCupcakes)
            )
        }
    }

    fun setFlavor(desiredFlavor: String) {
        _uiState.update { currentState -> currentState.copy(flavor = desiredFlavor) }
    }

    fun setDate(pickupDate: String) {
        _uiState.update { currentState -> currentState.copy(date = pickupDate) }
    }

    /**
     * Сброс заказа при нажатии «Отмена».
     *
     * Даты получения пересоздаются заново: если пользователь вернулся на старт
     * на следующий день, список дат должен начинаться с нового «сегодня».
     */
    fun resetOrder() {
        _uiState.value = OrderUiState(pickupOptions = pickupOptions())
    }

    /**
     * Стоимость = цена всех кексов плюс фиксированная доплата за самовывоз.
     *
     * @VisibleForTesting открывает функцию тестам: обычный unit-тест проверяет
     * границы (0 и 12 кексов) без запуска интерфейса.
     */
    @VisibleForTesting
    fun calculatePrice(quantity: Int = 1): String {
        var suggestedPrice = 0.0
        repeat(quantity) { suggestedPrice += PRICE_PER_CUPCAKE }
        suggestedPrice += PRICE_FOR_SAME_DAY_PICKUP
        return NumberFormat.getCurrencyInstance().format(suggestedPrice)
    }

    /**
     * Четыре даты самовывоза, начиная с сегодняшней.
     *
     * Использую Calendar и SimpleDateFormat, а не java.time: minSdk 24,
     * а java.time без desugaring доступен только с API 26.
     */
    private fun pickupOptions(): List<String> {
        val calendar = Calendar.getInstance()
        val formatter = SimpleDateFormat("EEE, d MMM", Locale.getDefault())
        return buildList {
            repeat(PICKUP_OPTIONS_COUNT) {
                add(formatter.format(calendar.time))
                calendar.add(Calendar.DAY_OF_MONTH, 1)
            }
        }
    }

    companion object {
        private const val PRICE_PER_CUPCAKE = 2.00
        private const val PRICE_FOR_SAME_DAY_PICKUP = 3.00
        private const val PICKUP_OPTIONS_COUNT = 4
    }
}
