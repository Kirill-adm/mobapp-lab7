package com.example.lunchtray.data

import com.example.lunchtray.R

/**
 * Меню ресторана.
 *
 * Каждая категория — отдельный список, потому что экраны выбора
 * не должны знать о порядке шагов: это забота графа навигации.
 */
object DataSource {

    val entrees: List<MenuItem> = listOf(
        MenuItem(R.string.entree_salmon, 8.99),
        MenuItem(R.string.entree_chicken_soup, 5.49),
        MenuItem(R.string.entree_veg_bowl, 6.99)
    )

    val sideDishes: List<MenuItem> = listOf(
        MenuItem(R.string.side_rice, 2.99),
        MenuItem(R.string.side_mashed_potatoes, 2.49),
        MenuItem(R.string.side_salad, 3.29)
    )

    val accompaniments: List<MenuItem> = listOf(
        MenuItem(R.string.accompaniment_ketchup, 0.99),
        MenuItem(R.string.accompaniment_mayo, 0.99),
        MenuItem(R.string.accompaniment_chili, 1.29)
    )
}
