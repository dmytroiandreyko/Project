package com.example.myproject

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myproject.ui.theme.sizes
import com.example.myproject.ui.theme.spacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(
    onBackClick: () -> Unit,
    viewModel: DetailsViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isFavorite by viewModel.isFavorite.collectAsStateWithLifecycle()
    val overImage = uiState is DetailsUiState.Loaded
    val buttonColors = if (overImage) {
        IconButtonDefaults.iconButtonColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
            contentColor = MaterialTheme.colorScheme.onSurface
        )
    } else {
        IconButtonDefaults.iconButtonColors()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent),
                navigationIcon = {
                    IconButton(onClick = onBackClick, colors = buttonColors) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Назад"
                        )
                    }
                },
                actions = {
                    if (uiState is DetailsUiState.Loaded || isFavorite) {
                        FavoriteButton(
                            isFavorite = isFavorite,
                            onClick = viewModel::onToggleFavorite,
                            colors = buttonColors
                        )
                    }
                }
            )
        }
    ) { padding ->
        val modifier = Modifier.padding(padding)
        when (val state = uiState) {
            DetailsUiState.Loading -> Column(modifier) { LoadingState() }
            is DetailsUiState.Error -> ErrorState(
                message = state.error.message,
                onRetry = viewModel::onRetry,
                modifier = modifier
            )
            DetailsUiState.NotFound -> StatusMessage(
                icon = Icons.Filled.Place,
                title = "Місце не знайдено",
                body = "Можливо, його було видалено або посилання хибне",
                actionLabel = "Повернутися назад",
                onAction = onBackClick,
                modifier = modifier
            )
            is DetailsUiState.Loaded -> PlaceDetailsContent(
                place = state.place,
                bottomInset = padding.calculateBottomPadding()
            )
        }
    }
}

@Composable
fun PlaceDetailsContent(
    place: PlaceDetails,
    modifier: Modifier = Modifier,
    bottomInset: Dp = MaterialTheme.spacing.xs
) {
    val spacing = MaterialTheme.spacing
    val sizes = MaterialTheme.sizes
    val heroHeight = if (isCompactHeight()) sizes.heroImageCompact else sizes.heroImage
    val sheetShape = RoundedCornerShape(
        topStart = sizes.sheetOverlap,
        topEnd = sizes.sheetOverlap
    )
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .verticalScroll(rememberScrollState())
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(heroHeight)
        ) {
            PlaceImage(
                url = place.imageUrl,
                contentDescription = place.title,
                modifier = Modifier.matchParentSize()
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            0f to MaterialTheme.colorScheme.surface,
                            0.35f to Color.Transparent
                        )
                    )
            )
        }
        Surface(
            shape = sheetShape,
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = heroHeight - sizes.sheetOverlap)
        ) {
            Column(
                modifier = Modifier.padding(
                    start = spacing.xl,
                    end = spacing.xl,
                    top = spacing.xl,
                    bottom = spacing.xxl + bottomInset
                )
            ) {
                Text(
                    text = place.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                place.description?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.padding(top = spacing.sm)
                    )
                }
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outlineVariant,
                    modifier = Modifier.padding(vertical = spacing.xl)
                )
                Text(
                    text = "Про місце",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = place.extract ?: "У статті поки немає вступу",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(top = spacing.sm)
                )
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = spacing.xl)
                ) {
                    Row(
                        modifier = Modifier.padding(spacing.lg),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(spacing.md)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = null,
                            modifier = Modifier.size(AssistChipDefaults.IconSize)
                        )
                        Text(
                            text = "Стаття української Вікіпедії · ID ${place.id}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}
