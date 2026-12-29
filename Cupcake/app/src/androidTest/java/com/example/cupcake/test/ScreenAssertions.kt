package com.example.cupcake.test

import androidx.navigation.NavController
import org.junit.Assert.assertEquals

/**
 * Проверка текущего маршрута по имени пункта назначения.
 *
 * Вынесена в расширение, чтобы каждый тест навигации не повторял
 * одинаковое обращение к currentBackStackEntry.
 */
fun NavController.assertCurrentRouteName(expectedRouteName: String) {
    assertEquals(expectedRouteName, currentBackStackEntry?.destination?.route)
}
