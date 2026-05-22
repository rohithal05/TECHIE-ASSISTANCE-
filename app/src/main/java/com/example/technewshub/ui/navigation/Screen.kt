package com.example.technewshub.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Public
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Space : Screen("space", "Space", Icons.Default.Public)
    object Engineering : Screen("engineering", "Engineering", Icons.Default.Computer)
    object AI : Screen("ai", "AI", Icons.Default.Memory)
    object Analytics : Screen("analytics", "Analytics", Icons.Default.Analytics)
}