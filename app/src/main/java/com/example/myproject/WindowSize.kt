package com.example.myproject

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration

private const val COMPACT_HEIGHT_DP = 480

@Composable
fun isCompactHeight(): Boolean = LocalConfiguration.current.screenHeightDp < COMPACT_HEIGHT_DP
