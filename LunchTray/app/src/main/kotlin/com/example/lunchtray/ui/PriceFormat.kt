package com.example.lunchtray.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import java.text.NumberFormat

/**
 * Форматирование цены для интерфейса.
 *
 * Форматтер создаётся один раз на цену и запоминается в композиции:
 * пересчёт при каждой перерисовке списка не нужен.
 */
@Composable
fun rememberPriceLabel(price: Double): String =
    remember(price) { NumberFormat.getCurrencyInstance().format(price) }
