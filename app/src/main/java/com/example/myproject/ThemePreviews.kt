package com.example.myproject

import android.content.res.Configuration
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.myproject.ui.theme.AppTheme
import com.example.myproject.ui.theme.spacing

@Preview(name = "Світла", showBackground = true)
@Preview(name = "Темна", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
annotation class LightDarkPreviews

private val samplePlace = Place(
    id = 3624,
    key = "Київ",
    title = "Київ",
    description = "столиця України",
    excerpt = "Київ — столиця та найбільше місто України, одне з найстаріших міст Європи.",
    category = PlaceCategory.CITY,
    imageUrl = null,
    distanceMeters = 1800
)

@Composable
private fun PreviewSurface(content: @Composable () -> Unit) {
    AppTheme {
        Surface(color = MaterialTheme.colorScheme.surface) { content() }
    }
}

@LightDarkPreviews
@Composable
private fun PlaceCardPreview() = PreviewSurface {
    PlacesList(
        places = listOf(samplePlace, samplePlace.copy(id = 1, title = "Софійський собор", category = PlaceCategory.LANDMARK, distanceMeters = null)),
        showDetails = true,
        favoriteIds = setOf(3624),
        onItemClick = {},
        onFavoriteClick = {}
    )
}

@LightDarkPreviews
@Composable
private fun DetailsPreview() = PreviewSurface {
    PlaceDetailsContent(
        place = PlaceDetails(
            id = 3624,
            title = "Київ",
            description = "столиця України",
            extract = samplePlace.excerpt,
            imageUrl = null
        ),
        bottomInset = MaterialTheme.spacing.xs
    )
}

@LightDarkPreviews
@Composable
private fun FavoritesEmptyPreview() = PreviewSurface { FavoritesEmptyState(onBrowseClick = {}) }

@LightDarkPreviews
@Composable
private fun SearchEmptyPreview() = PreviewSurface {
    SearchEmptyState(query = "Атлантида", category = PlaceCategory.CITY, onClear = {})
}

@LightDarkPreviews
@Composable
private fun ErrorPreview() = PreviewSurface {
    ErrorState(message = LoadError.NoNetwork.message, onRetry = {})
}

@LightDarkPreviews
@Composable
private fun EmptyPreview() = PreviewSurface {
    EmptyState(message = "Вікіпедія не знайшла статей у цій категорії", onRefresh = {})
}
