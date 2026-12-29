package com.example.cupcake.data

import com.example.cupcake.R

/**
 * Единый источник данных для экранов заказа.
 *
 * Ссылки на строки хранятся как Int и помечены в комментариях: тип не даёт
 * случайно подставить произвольное число вместо идентификатора ресурса.
 */
object DataSource {

    /** Доступные вкусы кексов — идентификаторы строк. */
    val flavors: List<Int> = listOf(
        R.string.vanilla,
        R.string.chocolate,
        R.string.red_velvet,
        R.string.birthday_cake
    )

    /**
     * Пары «идентификатор подписи кнопки — количество кексов».
     *
     * Первое значение Pair нужно только для отображения кнопки,
     * второе уходит в ViewModel как фактическое количество.
     */
    val quantityOptions: List<Pair<Int, Int>> = listOf(
        R.string.one_cupcake to 1,
        R.string.six_cupcakes to 6,
        R.string.twelve_cupcakes to 12
    )
}
