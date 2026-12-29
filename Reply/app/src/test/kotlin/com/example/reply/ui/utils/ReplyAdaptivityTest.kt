package com.example.reply.ui.utils

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Проверка правил адаптива без эмулятора.
 *
 * Раньше выбор раскладки был записан прямо в composable ReplyApp,
 * и проверить его можно было только глазами на трёх размерах окна.
 * После выноса в чистые функции правила стали обычными данными,
 * которые сравниваются с константами enum-ов.
 */
class ReplyAdaptivityTest {

    @Test
    fun compactWidth_usesBottomNavigationAndListOnly() {
        assertEquals(
            ReplyNavigationType.BOTTOM_NAVIGATION,
            navigationTypeFor(WindowWidthSizeClass.Compact)
        )
        assertEquals(
            ReplyContentType.LIST_ONLY,
            contentTypeFor(WindowWidthSizeClass.Compact)
        )
    }

    @Test
    fun mediumWidth_usesRailButStillListOnly() {
        assertEquals(
            ReplyNavigationType.NAVIGATION_RAIL,
            navigationTypeFor(WindowWidthSizeClass.Medium)
        )
        // На среднем экране письмо рядом со списком ещё не помещается.
        assertEquals(
            ReplyContentType.LIST_ONLY,
            contentTypeFor(WindowWidthSizeClass.Medium)
        )
    }

    @Test
    fun expandedWidth_showsDrawerAndDetailPane() {
        assertEquals(
            ReplyNavigationType.PERMANENT_NAVIGATION_DRAWER,
            navigationTypeFor(WindowWidthSizeClass.Expanded)
        )
        assertEquals(
            ReplyContentType.LIST_AND_DETAIL,
            contentTypeFor(WindowWidthSizeClass.Expanded)
        )
    }

    /**
     * Инвариант: письмо рядом со списком показывается ровно на одном
     * классе ширины. Если правило поменяют, тест укажет на расхождение
     * с макетом раньше, чем это заметит проверяющий на устройстве.
     */
    @Test
    fun detailPane_isShownOnlyOnExpandedWidth() {
        val widths = listOf(
            WindowWidthSizeClass.Compact,
            WindowWidthSizeClass.Medium,
            WindowWidthSizeClass.Expanded
        )
        val withDetail = widths.filter { contentTypeFor(it) == ReplyContentType.LIST_AND_DETAIL }

        assertEquals(listOf(WindowWidthSizeClass.Expanded), withDetail)
    }
}
