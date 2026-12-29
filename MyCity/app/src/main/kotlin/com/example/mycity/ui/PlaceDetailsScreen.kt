package com.example.mycity.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.example.mycity.R
import com.example.mycity.data.Place

/**
 * Экран места.
 *
 * Решение об адаптивной раскладке принимается по фактической ширине
 * (BoxWithConstraints), а не по классу окна: если места хватает,
 * фото и текст стоят рядом, иначе — друг под другом.
 */
@Composable
fun PlaceDetailsScreen(
    place: Place?,
    isFavorite: Boolean,
    onFavoriteToggle: (Place) -> Unit,
    modifier: Modifier = Modifier
) {
    if (place == null) {
        Text(
            text = stringResource(R.string.place_not_found),
            modifier = modifier.padding(dimensionResource(R.dimen.padding_medium))
        )
        return
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWide = maxWidth >= dimensionResource(R.dimen.detail_breakpoint)

        if (isWide) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(dimensionResource(R.dimen.padding_medium)),
                horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_large))
            ) {
                PlacePhoto(
                    place = place,
                    modifier = Modifier
                        .weight(0.45f)
                        .fillMaxHeight(),
                    shape = RoundedCornerShape(dimensionResource(R.dimen.card_corner))
                )
                DetailsColumn(
                    place = place,
                    isFavorite = isFavorite,
                    onFavoriteToggle = onFavoriteToggle,
                    modifier = Modifier.weight(0.55f)
                )
            }
        } else {
            Column(modifier = Modifier.fillMaxSize()) {
                PlacePhoto(
                    place = place,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            start = dimensionResource(R.dimen.padding_medium),
                            end = dimensionResource(R.dimen.padding_medium),
                            top = dimensionResource(R.dimen.padding_medium)
                        )
                        .height(dimensionResource(R.dimen.details_photo_height)),
                    shape = RoundedCornerShape(dimensionResource(R.dimen.card_corner))
                )
                DetailsColumn(
                    place = place,
                    isFavorite = isFavorite,
                    onFavoriteToggle = onFavoriteToggle,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
private fun DetailsColumn(
    place: Place,
    isFavorite: Boolean,
    onFavoriteToggle: (Place) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(dimensionResource(R.dimen.padding_medium)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
    ) {
        item {
            Text(
                text = place.name,
                style = MaterialTheme.typography.headlineMedium
            )
        }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = null,
                    tint = Color(0xFFF9A825),
                    modifier = Modifier.size(dimensionResource(R.dimen.rating_icon_size))
                )
                Text(
                    text = stringResource(R.string.rating_value, place.rating),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(start = dimensionResource(R.dimen.padding_tiny))
                )
                Text(
                    text = stringResource(R.string.reviews_count, place.reviews),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.outline,
                    modifier = Modifier.padding(start = dimensionResource(R.dimen.padding_small))
                )
            }
        }
        item {
            InfoRow(
                icon = Icons.Filled.Place,
                label = stringResource(R.string.address_label),
                value = place.address
            )
        }
        item {
            InfoRow(
                icon = Icons.Filled.Schedule,
                label = stringResource(R.string.hours_label),
                value = place.hours
            )
        }
        item {
            HorizontalDivider(
                modifier = Modifier.padding(vertical = dimensionResource(R.dimen.padding_small))
            )
        }
        item {
            Text(
                text = stringResource(R.string.about_label),
                style = MaterialTheme.typography.titleMedium
            )
        }
        item {
            Text(
                text = place.description,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        item {
            Button(
                onClick = { onFavoriteToggle(place) },
                modifier = Modifier.padding(top = dimensionResource(R.dimen.padding_medium))
            ) {
                Icon(
                    imageVector = if (isFavorite) {
                        Icons.Filled.Favorite
                    } else {
                        Icons.Filled.FavoriteBorder
                    },
                    contentDescription = null,
                    modifier = Modifier.size(dimensionResource(R.dimen.rating_icon_size))
                )
                Text(
                    text = stringResource(
                        if (isFavorite) R.string.favorite_remove else R.string.favorite_add
                    ),
                    modifier = Modifier.padding(start = dimensionResource(R.dimen.padding_small))
                )
            }
        }
    }
}

@Composable
private fun InfoRow(
    icon: ImageVector,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier, verticalAlignment = Alignment.Top) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(dimensionResource(R.dimen.rating_icon_size))
        )
        Column(modifier = Modifier.padding(start = dimensionResource(R.dimen.padding_small))) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.outline
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
