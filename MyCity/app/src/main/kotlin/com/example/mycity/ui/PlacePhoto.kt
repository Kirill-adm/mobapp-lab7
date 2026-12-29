package com.example.mycity.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.dimensionResource
import com.example.mycity.R
import com.example.mycity.data.CategoryIds
import com.example.mycity.data.Place

/**
 * Пара цветов градиента для «фотографии» места.
 *
 * Настоящих снимков в демо-каталоге нет, поэтому фото имитируется
 * градиентом и иконкой категории. Палитра зависит от категории
 * и номера варианта, чтобы соседние карточки различались.
 */
private val palettes: Map<String, List<Pair<Color, Color>>> = mapOf(
    CategoryIds.Restaurants to listOf(
        Color(0xFFE65100) to Color(0xFFFFB74D),
        Color(0xFFBF360C) to Color(0xFFFF8A65)
    ),
    CategoryIds.Parks to listOf(
        Color(0xFF1B5E20) to Color(0xFF81C784),
        Color(0xFF00695C) to Color(0xFF4DB6AC)
    ),
    CategoryIds.Coffee to listOf(
        Color(0xFF4E342E) to Color(0xFFBCAAA4),
        Color(0xFF6D4C41) to Color(0xFFD7CCC8)
    ),
    CategoryIds.Cinemas to listOf(
        Color(0xFF283593) to Color(0xFF9FA8DA),
        Color(0xFF4A148C) to Color(0xFFBA68C8)
    ),
    CategoryIds.Malls to listOf(
        Color(0xFF01579B) to Color(0xFF4FC3F7),
        Color(0xFF006064) to Color(0xFF80DEEA)
    )
)

private val fallbackColors = Color(0xFF37474F) to Color(0xFF90A4AE)

fun placeColors(place: Place): Pair<Color, Color> {
    val variants = palettes[place.categoryId] ?: return fallbackColors
    return variants[place.palette % variants.size]
}

/**
 * Иллюстрация места: градиент, декоративные круги и иконка категории.
 *
 * contentDescription у иконки пустой: изображение декоративное,
 * а название места озвучивается отдельным текстом карточки.
 *
 * shape по умолчанию — прямоугольник: в карточке верхние углы обрезает
 * сама Card, и повторное скругление оставило бы светлые вырезы по краям.
 * Экраны места передают круглую форму явно, потому что там фото лежит
 * на фоне без карточки.
 */
@Composable
fun PlacePhoto(
    place: Place,
    modifier: Modifier = Modifier,
    shape: Shape = RectangleShape
) {
    val (start, end) = placeColors(place)
    Box(
        modifier = modifier
            .clip(shape)
            .background(Brush.verticalGradient(listOf(start, end)))
    ) {
        PhotoDecorations()
        Icon(
            imageVector = categoryIcon(place.categoryId),
            contentDescription = null,
            tint = Color.White.copy(alpha = 0.85f),
            modifier = Modifier
                .align(Alignment.Center)
                .size(dimensionResource(R.dimen.photo_icon_size))
        )
    }
}

@Composable
private fun BoxScope.PhotoDecorations() {
    Canvas(modifier = Modifier.matchParentSize()) {
        drawCircle(
            color = Color.White.copy(alpha = 0.16f),
            radius = size.minDimension * 0.35f,
            center = Offset(size.width * 0.82f, size.height * 0.18f)
        )
        drawCircle(
            color = Color.White.copy(alpha = 0.10f),
            radius = size.minDimension * 0.55f,
            center = Offset(size.width * 0.10f, size.height * 0.92f)
        )
    }
}
