package com.example.lunchtray.ui

import androidx.lifecycle.ViewModel
import com.example.lunchtray.data.MenuItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Хранит заказ между экранами.
 *
 * Каждый шаг меняет только свою позицию: экран основного блюда не может
 * случайно сбросить гарнир, потому что методов для этого у него нет.
 */
class OrderViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(OrderUiState())
    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()

    fun setEntree(item: MenuItem) {
        _uiState.update { currentState -> currentState.copy(entree = item) }
    }

    fun setSideDish(item: MenuItem) {
        _uiState.update { currentState -> currentState.copy(sideDish = item) }
    }

    fun setAccompaniment(item: MenuItem) {
        _uiState.update { currentState -> currentState.copy(accompaniment = item) }
    }

    /** Отмена и отправка возвращают заказ в исходное состояние. */
    fun resetOrder() {
        _uiState.value = OrderUiState()
    }
}
