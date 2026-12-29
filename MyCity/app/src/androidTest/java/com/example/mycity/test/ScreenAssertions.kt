package com.example.mycity.test

import androidx.navigation.NavController
import org.junit.Assert.assertEquals

/**
 * Проверка текущего маршрута по шаблону пункта назначения.
 */
fun NavController.assertCurrentRouteName(expectedRouteName: String) {
    assertEquals(expectedRouteName, currentBackStackEntry?.destination?.route)
}
