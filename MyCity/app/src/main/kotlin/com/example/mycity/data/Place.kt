package com.example.mycity.data

/**
 * Место в городе.
 *
 * Тексты хранятся строками, а не ресурсами: в реальном приложении они
 * пришли бы из сети или базы, поэтому слой данных не зависит от res.
 * Цветовая палитра задаётся номером: сам слой данных о цвете не думает.
 */
data class Place(
    val id: String,
    val categoryId: String,
    val name: String,
    val address: String,
    val description: String,
    val rating: Double,
    val reviews: Int,
    val hours: String,
    val palette: Int = 0
)
