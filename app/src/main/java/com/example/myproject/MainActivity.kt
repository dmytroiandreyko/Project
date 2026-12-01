package com.example.myproject

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.ImageLoader
import coil3.compose.setSingletonImageLoaderFactory
import coil3.network.okhttp.OkHttpNetworkFetcherFactory
import coil3.request.crossfade
import com.example.myproject.ui.theme.AppTheme
import com.example.myproject.ui.theme.spacing
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            setSingletonImageLoaderFactory { context ->
                ImageLoader.Builder(context)
                    .components {
                        add(OkHttpNetworkFetcherFactory(callFactory = { WikiNetwork.okHttpClient }))
                    }
                    .crossfade(true)
                    .build()
            }
            AppTheme {
                AppNavHost()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onItemClick: (Place) -> Unit,
    onSettingsClick: () -> Unit,
    onFavoritesClick: () -> Unit,
    viewModel: MainViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(uiState.refreshError) {
        val refreshError = uiState.refreshError ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(refreshError.message)
        viewModel.onRefreshErrorShown()
    }

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            viewModel.onNearbySelected()
        } else {
            scope.launch {
                val result = snackbarHostState.showSnackbar(
                    message = "Без доступу до місцезнаходження розділ «Поруч» недоступний",
                    actionLabel = "Налаштування",
                    duration = SnackbarDuration.Long
                )
                if (result == SnackbarResult.ActionPerformed) {
                    context.startActivity(
                        Intent(
                            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                            Uri.fromParts("package", context.packageName, null)
                        )
                    )
                }
            }
        }
    }
    val onNearbyClick = {
        if (LocationProvider(context).hasPermission()) {
            viewModel.onNearbySelected()
        } else {
            locationPermissionLauncher.launch(Manifest.permission.ACCESS_COARSE_LOCATION)
        }
    }

    val compactHeight = isCompactHeight()
    val searchField: @Composable (Dp) -> Unit = { horizontalPadding ->
        SearchField(
            query = uiState.query,
            onQueryChange = viewModel::onQueryChange,
            onSearch = viewModel::onSearchSubmit,
            onClear = viewModel::onClearQuery,
            horizontalPadding = horizontalPadding
        )
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    if (compactHeight) {
                        searchField(MaterialTheme.spacing.none)
                    } else {
                        Text(
                            text = stringResource(R.string.app_name),
                            style = MaterialTheme.typography.headlineSmall
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onFavoritesClick) {
                        Icon(
                            imageVector = Icons.Filled.Favorite,
                            contentDescription = "Моя добірка"
                        )
                    }
                    IconButton(onClick = onSettingsClick) {
                        Icon(
                            imageVector = Icons.Filled.Settings,
                            contentDescription = "Налаштування"
                        )
                    }
                }
            )
        }
    ) { padding ->
        val listState = rememberSaveable(
            uiState.selectedCategory,
            uiState.isNearby,
            uiState.activeQuery,
            saver = LazyListState.Saver
        ) {
            LazyListState()
        }
        Column(modifier = Modifier.padding(top = padding.calculateTopPadding())) {
            if (!compactHeight) searchField(MaterialTheme.spacing.lg)
            CategoryFilterRow(
                categories = uiState.categories,
                selected = uiState.selectedCategory,
                nearbySelected = uiState.isNearby,
                onSelect = viewModel::onCategorySelected,
                onNearbyClick = onNearbyClick,
                showNearby = !uiState.isSearching
            )
            val onRetry = if (uiState.isNearby) onNearbyClick else viewModel::onRetry
            val error = uiState.error
            PullToRefreshBox(
                isRefreshing = uiState.isRefreshing,
                onRefresh = viewModel::onRefresh,
                modifier = Modifier.fillMaxSize()
            ) {
                when {
                    uiState.isLoading -> LoadingState()
                    error != null -> ErrorState(message = error.message, onRetry = onRetry)
                    uiState.places.isEmpty() && uiState.isSearching -> SearchEmptyState(
                        query = uiState.activeQuery,
                        category = uiState.selectedCategory,
                        onClear = viewModel::onClearQuery
                    )
                    uiState.places.isEmpty() -> EmptyState(
                        message = if (uiState.isNearby) {
                            "У радіусі 10 км немає статей Вікіпедії про місця"
                        } else {
                            "Вікіпедія не знайшла статей у цій категорії"
                        },
                        onRefresh = onRetry
                    )
                    else ->
                        PlacesList(
                            places = uiState.places,
                            showDetails = uiState.showDetails,
                            favoriteIds = uiState.favoriteIds,
                            onItemClick = onItemClick,
                            onFavoriteClick = viewModel::onToggleFavorite,
                            state = listState,
                            bottomInset = padding.calculateBottomPadding()
                        )
                }
            }
        }
    }
}

@Composable
fun PlacesList(
    places: List<Place>,
    showDetails: Boolean,
    favoriteIds: Set<Int>,
    onItemClick: (Place) -> Unit,
    onFavoriteClick: (Place) -> Unit,
    modifier: Modifier = Modifier,
    state: LazyListState = rememberLazyListState(),
    bottomInset: Dp = 0.dp
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        state = state,
        contentPadding = PaddingValues(
            start = MaterialTheme.spacing.lg,
            top = MaterialTheme.spacing.sm,
            end = MaterialTheme.spacing.lg,
            bottom = MaterialTheme.spacing.lg + bottomInset
        ),
        verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.lg)
    ) {
        items(
            items = places,
            key = { it.id },
            contentType = { "place" }
        ) { place ->
            PlaceCard(
                place = place,
                showDetails = showDetails,
                isFavorite = place.id in favoriteIds,
                onClick = onItemClick,
                onFavoriteClick = onFavoriteClick
            )
        }
    }
}

