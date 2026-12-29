package com.example.mycity.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import com.example.mycity.R
import com.example.mycity.data.Category
import com.example.mycity.data.Place

/**
 * Список мест выбранной категории.
 *
 * Карточки фото и текста собираются в одну сетку: на узком экране
 * это одна колонка, на широком — две или три.
 */
@Composable
fun PlacesScreen(
    category: Category?,
    places: List<Place>,
    favoritePlaceIds: Set<String>,
    onPlaceClicked: (Place) -> Unit,
    onFavoriteToggle: (Place) -> Unit,
    modifier: Modifier = Modifier
) {
    if (category == null) {
        Text(
            text = stringResource(R.string.category_not_found),
            modifier = modifier.padding(dimensionResource(R.dimen.padding_medium))
        )
        return
    }

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = dimensionResource(R.dimen.place_min_width)),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(dimensionResource(R.dimen.padding_medium)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.grid_spacing)),
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.grid_spacing))
    ) {
        items(places, key = { place -> place.id }) { place ->
            PlaceCard(
                place = place,
                isFavorite = place.id in favoritePlaceIds,
                onClick = { onPlaceClicked(place) },
                onFavoriteToggle = { onFavoriteToggle(place) }
            )
        }
    }
}

/**
 * Карточка места: иллюстрация, название, рейтинг, адрес и избранное.
 *
 * Кнопка избранного вынесена в угол фотографии и перекрывает её:
 * так нажатие на сердечко не открывает экран места.
 */
@Composable
fun PlaceCard(
    place: Place,
    isFavorite: Boolean,
    onClick: () -> Unit,
    onFavoriteToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(dimensionResource(R.dimen.card_corner)))
            .clickable(onClick = onClick)
    ) {
        Column {
            Box {
                PlacePhoto(
                    place = place,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(dimensionResource(R.dimen.place_photo_height))
                )
                IconButton(
                    onClick = onFavoriteToggle,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(dimensionResource(R.dimen.padding_small))
                        .size(dimensionResource(R.dimen.favorite_button_size))
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.85f))
                ) {
                    Icon(
                        imageVector = if (isFavorite) {
                            Icons.Filled.Favorite
                        } else {
                            Icons.Filled.FavoriteBorder
                        },
                        contentDescription = stringResource(R.string.favorite_description),
                        tint = if (isFavorite) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.outline
                        }
                    )
                }
            }
            Column(
                modifier = Modifier.padding(dimensionResource(R.dimen.padding_medium))
            ) {
                Text(
                    text = place.name,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = dimensionResource(R.dimen.padding_small))
                ) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = Color(0xFFF9A825),
                        modifier = Modifier.size(dimensionResource(R.dimen.rating_icon_size))
                    )
                    Text(
                        text = stringResource(R.string.rating_value, place.rating),
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(start = dimensionResource(R.dimen.padding_tiny))
                    )
                    Text(
                        text = stringResource(R.string.reviews_count, place.reviews),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.outline,
                        modifier = Modifier.padding(start = dimensionResource(R.dimen.padding_small))
                    )
                }
                Text(
                    text = place.address,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.outline,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
