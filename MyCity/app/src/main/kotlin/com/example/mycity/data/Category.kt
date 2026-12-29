package com.example.mycity.data

import androidx.annotation.StringRes

/**
 * Категория мест: рестораны, парки, кофейни, кинотеатры, торговые центры.
 *
 * Заголовок — строковый ресурс: список категорий переводится вместе
 * с остальным интерфейсом, а идентификатор остаётся стабильным ключом.
 */
data class Category(
    val id: String,
    @param:StringRes val title: Int
)

/** Идентификаторы категорий: используются и в данных, и в навигации. */
object CategoryIds {
    const val Restaurants = "restaurants"
    const val Parks = "parks"
    const val Coffee = "coffee"
    const val Cinemas = "cinemas"
    const val Malls = "malls"
}
