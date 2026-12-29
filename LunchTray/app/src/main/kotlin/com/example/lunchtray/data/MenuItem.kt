package com.example.lunchtray.data

import androidx.annotation.StringRes

/**
 * Позиция меню: название и цена.
 *
 * Название хранится ссылкой на строковый ресурс: один и тот же объект
 * используется и в списке выбора, и в чеке, поэтому перевод подставляется
 * в обоих местах одинаково.
 */
data class MenuItem(
    @param:StringRes val nameRes: Int,
    val price: Double
)
