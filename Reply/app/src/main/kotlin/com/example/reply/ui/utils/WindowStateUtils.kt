package com.example.reply.ui.utils

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass

/**
 * Тип навигационного элемента, который соответствует размеру окна.
 *
 * Телефон — нижняя панель, средний экран — rail, широкий — постоянное меню.
 */
enum class ReplyNavigationType {
    BOTTOM_NAVIGATION,
    NAVIGATION_RAIL,
    PERMANENT_NAVIGATION_DRAWER
}

/**
 * Сколько содержимого показывать одновременно.
 *
 * LIST_ONLY — только список писем, LIST_AND_DETAIL — список и письмо рядом.
 */
enum class ReplyContentType {
    LIST_ONLY,
    LIST_AND_DETAIL
}

/**
 * Тип навигации для класса ширины окна.
 *
 * Функция чистая: она не обращается к Composition и не читает состояние
 * приложения, поэтому решение об адаптиве проверяется обычным
 * unit-тестом, без эмулятора и без изменения размера окна.
 *
 * Ветвь else оставлена на случай, если в WindowWidthSizeClass появится
 * новый класс: приложение продолжит работать в телефонной раскладке,
 * а не упадёт на неисчерпывающем when.
 */
fun navigationTypeFor(windowSize: WindowWidthSizeClass): ReplyNavigationType =
    when (windowSize) {
        WindowWidthSizeClass.Compact -> ReplyNavigationType.BOTTOM_NAVIGATION
        WindowWidthSizeClass.Medium -> ReplyNavigationType.NAVIGATION_RAIL
        WindowWidthSizeClass.Expanded -> ReplyNavigationType.PERMANENT_NAVIGATION_DRAWER
        else -> ReplyNavigationType.BOTTOM_NAVIGATION
    }

/**
 * Сколько содержимого показывать одновременно.
 *
 * Письмо рядом со списком помещается только на широком экране: на
 * среднем rail уже занимает часть ширины, и две колонки стали бы тесными.
 */
fun contentTypeFor(windowSize: WindowWidthSizeClass): ReplyContentType =
    when (windowSize) {
        WindowWidthSizeClass.Compact -> ReplyContentType.LIST_ONLY
        WindowWidthSizeClass.Medium -> ReplyContentType.LIST_ONLY
        WindowWidthSizeClass.Expanded -> ReplyContentType.LIST_AND_DETAIL
        else -> ReplyContentType.LIST_ONLY
    }
