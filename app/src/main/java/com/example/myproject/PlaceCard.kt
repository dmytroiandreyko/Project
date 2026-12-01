package com.example.myproject

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import com.example.myproject.ui.theme.extendedColors
import com.example.myproject.ui.theme.sizes
import com.example.myproject.ui.theme.spacing
import java.util.Locale

@Composable
fun PlaceCard(
    place: Place,
    showDetails: Boolean,
    isFavorite: Boolean,
    onClick: (Place) -> Unit,
    onFavoriteClick: (Place) -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = MaterialTheme.spacing
    Card(
        onClick = { onClick(place) },
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            contentColor = MaterialTheme.colorScheme.onSurface
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(MaterialTheme.sizes.cardImage)
        ) {
            PlaceImage(
                url = place.imageUrl,
                contentDescription = place.title,
                modifier = Modifier.matchParentSize()
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(imageScrimBrush())
            )
            Row(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(spacing.md),
                horizontalArrangement = Arrangement.spacedBy(spacing.sm)
            ) {
                place.category?.let { PlaceTag(text = it.label) }
                place.distanceMeters?.let { distance ->
                    PlaceTag(text = formatDistance(distance), icon = Icons.Filled.LocationOn)
                }
            }
            FavoriteButton(
                isFavorite = isFavorite,
                onClick = { onFavoriteClick(place) },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(spacing.xs),
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
            )
            Text(
                text = place.title,
                color = MaterialTheme.extendedColors.onImage,
                style = MaterialTheme.typography.titleLarge,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(spacing.lg)
            )
        }
        if (showDetails) {
            Column(
                modifier = Modifier.padding(
                    start = spacing.lg,
                    end = spacing.lg,
                    top = spacing.md,
                    bottom = spacing.lg
                ),
                verticalArrangement = Arrangement.spacedBy(spacing.xs)
            ) {
                place.description?.let { description ->
                    Text(
                        text = description,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.secondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Text(
                    text = place.excerpt,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun imageScrimBrush(): Brush = Brush.verticalGradient(
    0f to Color.Transparent,
    0.45f to Color.Transparent,
    1f to MaterialTheme.extendedColors.imageScrim
)

@Composable
fun PlaceTag(text: String, modifier: Modifier = Modifier, icon: ImageVector? = null) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = MaterialTheme.spacing.sm,
                vertical = MaterialTheme.spacing.xs
            ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.xs)
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(AssistChipDefaults.IconSize)
                )
            }
            Text(text = text, style = MaterialTheme.typography.labelMedium)
        }
    }
}

@Composable
fun FavoriteButton(
    isFavorite: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    colors: IconButtonColors = IconButtonDefaults.iconButtonColors()
) {
    IconButton(onClick = onClick, modifier = modifier, colors = colors) {
        Icon(
            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
            contentDescription = if (isFavorite) "Прибрати з добірки" else "Додати до добірки",
            tint = if (isFavorite) MaterialTheme.extendedColors.favorite else LocalContentColor.current
        )
    }
}

private fun formatDistance(meters: Int): String =
    if (meters < 1000) "$meters м" else String.format(Locale.getDefault(), "%.1f км", meters / 1000.0)
