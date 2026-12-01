package com.example.myproject

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import com.example.myproject.ui.theme.sizes
import com.example.myproject.ui.theme.spacing

@Composable
fun LoadingState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(color = MaterialTheme.colorScheme.secondary)
    }
}

@Composable
fun StatusMessage(
    icon: ImageVector,
    title: String,
    body: String?,
    actionLabel: String,
    onAction: () -> Unit,
    modifier: Modifier = Modifier,
    badgeColor: Color = MaterialTheme.colorScheme.secondaryContainer,
    onBadgeColor: Color = MaterialTheme.colorScheme.onSecondaryContainer,
    actionIcon: ImageVector? = null,
    prominentAction: Boolean = false
) {
    val compactHeight = isCompactHeight()
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .heightIn(min = maxHeight)
                .padding(MaterialTheme.spacing.xxl),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (!compactHeight) Surface(
                shape = CircleShape,
                color = badgeColor,
                contentColor = onBadgeColor,
                modifier = Modifier.size(MaterialTheme.sizes.stateIconBadge)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        modifier = Modifier.size(MaterialTheme.sizes.stateIcon)
                    )
                }
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(
                    top = if (compactHeight) MaterialTheme.spacing.none else MaterialTheme.spacing.xl
                )
            )
            if (body != null) {
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = MaterialTheme.spacing.sm)
                )
            }
            val buttonModifier = Modifier.padding(top = MaterialTheme.spacing.xl)
            val buttonContent: @Composable () -> Unit = {
                if (actionIcon != null) {
                    Icon(
                        imageVector = actionIcon,
                        contentDescription = null,
                        modifier = Modifier.size(ButtonDefaults.IconSize)
                    )
                    Text(
                        text = actionLabel,
                        modifier = Modifier.padding(start = ButtonDefaults.IconSpacing)
                    )
                } else {
                    Text(actionLabel)
                }
            }
            if (prominentAction) {
                Button(onClick = onAction, modifier = buttonModifier) { buttonContent() }
            } else {
                FilledTonalButton(onClick = onAction, modifier = buttonModifier) { buttonContent() }
            }
        }
    }
}

@Composable
fun ErrorState(message: String, onRetry: () -> Unit, modifier: Modifier = Modifier) {
    StatusMessage(
        icon = Icons.Filled.Warning,
        title = "Не вдалося завантажити",
        body = message,
        actionLabel = "Спробувати ще раз",
        onAction = onRetry,
        modifier = modifier,
        badgeColor = MaterialTheme.colorScheme.errorContainer,
        onBadgeColor = MaterialTheme.colorScheme.onErrorContainer,
        actionIcon = Icons.Filled.Refresh,
        prominentAction = true
    )
}

@Composable
fun SearchEmptyState(query: String, category: PlaceCategory?, onClear: () -> Unit) {
    StatusMessage(
        icon = Icons.Filled.Search,
        title = "За запитом «$query» нічого не знайдено",
        body = if (category != null) {
            "Шукали в категорії «${category.label}». Спробуйте інше слово або виберіть «Усі»."
        } else {
            "Спробуйте інше слово або перевірте написання."
        },
        actionLabel = "Очистити пошук",
        onAction = onClear
    )
}

@Composable
fun EmptyState(message: String, onRefresh: () -> Unit) {
    StatusMessage(
        icon = Icons.Filled.Place,
        title = "Тут поки нічого немає",
        body = message,
        actionLabel = "Оновити",
        onAction = onRefresh,
        actionIcon = Icons.Filled.Refresh
    )
}

@Composable
fun FavoritesEmptyState(onBrowseClick: () -> Unit) {
    StatusMessage(
        icon = Icons.Filled.FavoriteBorder,
        title = "У добірці поки порожньо",
        body = "Торкніться сердечка на картці в каталозі або на сторінці місця, і воно чекатиме вас тут навіть після перезапуску.",
        actionLabel = "Перейти до каталогу",
        onAction = onBrowseClick,
        badgeColor = MaterialTheme.colorScheme.primaryContainer,
        onBadgeColor = MaterialTheme.colorScheme.onPrimaryContainer,
        prominentAction = true
    )
}
