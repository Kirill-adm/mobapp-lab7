package com.example.cupcake.ui

/**
 * Полное состояние заказа в одном объекте.
 *
 * Отдельные поля могли бы рассинхронизироваться: например, цена обновилась,
 * а количество ещё нет. Один иммутабельный объект такой возможности не даёт.
 */
data class OrderUiState(
    val quantity: Int = 0,
    val flavor: String = "",
    val date: String = "",
    val price: String = "",
    val pickupOptions: List<String> = emptyList()
)
