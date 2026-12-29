package com.example.mycity.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.mycity.data.CategoryIds

/**
 * Сопоставление категории и иконки Material.
 *
 * Отображение живёт в UI-слое: слой данных не тянет за собой Compose,
 * поэтому каталог можно переиспользовать где угодно.
 */
fun categoryIcon(categoryId: String): ImageVector = when (categoryId) {
    CategoryIds.Restaurants -> Icons.Filled.Restaurant
    CategoryIds.Parks -> Icons.Filled.Park
    CategoryIds.Coffee -> Icons.Filled.LocalCafe
    CategoryIds.Cinemas -> Icons.Filled.Movie
    CategoryIds.Malls -> Icons.Filled.ShoppingBag
    else -> Icons.Filled.Place
}
