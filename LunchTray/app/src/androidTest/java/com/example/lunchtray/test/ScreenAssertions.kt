package com.example.lunchtray.test

import androidx.navigation.NavController
import org.junit.Assert.assertEquals

/**
 * Проверка текущего маршрута по имени пункта назначения.
 */
fun NavController.assertCurrentRouteName(expectedRouteName: String) {
    assertEquals(expectedRouteName, currentBackStackEntry?.destination?.route)
}
