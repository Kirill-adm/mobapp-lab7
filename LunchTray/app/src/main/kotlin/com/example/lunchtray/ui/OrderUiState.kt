package com.example.lunchtray.ui

import com.example.lunchtray.data.MenuItem

/**
 * Состояние заказа.
 *
 * Стоимость не хранится отдельным полем: она вычисляется из выбранных
 * позиций, поэтому цена в чеке не может рассинхронизироваться с составом.
 */
data class OrderUiState(
    val entree: MenuItem? = null,
    val sideDish: MenuItem? = null,
    val accompaniment: MenuItem? = null
) {
    val total: Double
        get() = listOfNotNull(entree, sideDish, accompaniment).sumOf { it.price }

    val isEmpty: Boolean
        get() = entree == null && sideDish == null && accompaniment == null
}
