package com.example.technewshub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.technewshub.ui.navigation.NavGraph
import com.example.technewshub.ui.navigation.Screen
import com.example.technewshub.ui.theme.TechPulseTheme
import com.example.technewshub.viewmodel.NewsViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TechPulseTheme {
                TechPulseApp()
            }
        }
    }
}

@Composable
fun TechPulseApp() {
    val navController = rememberNavController()
    val viewModel: NewsViewModel = viewModel()
    val screens = listOf(
        Screen.Home,
        Screen.Space,
        Screen.Engineering,
        Screen.AI,
        Screen.Analytics
    )

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = androidx.compose.ui.graphics.Color.Black,
                tonalElevation = 0.dp
            ) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                screens.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = null) },
                        label = { Text(screen.title, fontSize = 10.sp) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = com.example.technewshub.ui.theme.AccentPurple,
                            selectedTextColor = com.example.technewshub.ui.theme.AccentPurple,
                            unselectedIconColor = com.example.technewshub.ui.theme.TextSecondary,
                            unselectedTextColor = com.example.technewshub.ui.theme.TextSecondary,
                            indicatorColor = androidx.compose.ui.graphics.Color.Transparent
                        ),
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavGraph(
            navController = navController,
            viewModel = viewModel,
            modifier = Modifier.padding(innerPadding)
        )
    }
}