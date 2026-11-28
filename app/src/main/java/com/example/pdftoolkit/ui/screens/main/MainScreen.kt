package com.example.pdftoolkit.ui.screens.main

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.pdftoolkit.ui.screens.components.AppBackTopBar
import com.example.pdftoolkit.ui.screens.components.AppBottomBar
import com.example.pdftoolkit.ui.screens.components.AppTopBar
import com.example.pdftoolkit.ui.screens.navigations.AppNavigation
import com.example.pdftoolkit.ui.screens.navigations.Screen
import com.example.pdftoolkit.ui.screens.navigations.allScreens
import com.example.pdftoolkit.ui.screens.navigations.navigateToScan
import com.example.pdftoolkit.ui.screens.navigations.navigateToTopLevel
import com.example.pdftoolkit.ui.theme.AppColors

/**
 * Main container.
 * - Top bar + Bottom nav bar sirf tab screens (Home, Tools, Files, Settings) par dikhte hain.
 * - History ek separate screen hai (Home ke "See All" se khulti hai): back-arrow top bar, bottom bar nahi.
 * - Tool screens (Merge, Split, Watermark, etc.) par dono hide rehte hain.
 */
@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val currentScreen = allScreens.firstOrNull { it.route == currentRoute } ?: Screen.Home

    val isTopLevelRoute = currentRoute in setOf(
        Screen.Home.route,
        Screen.Tools.route,
        Screen.Files.route,
        Screen.Settings.route
    )
    val isHistoryRoute = currentRoute == Screen.History.route

    Scaffold(
        containerColor = AppColors.Background,
        topBar = {
            when {
                isTopLevelRoute -> AppTopBar(subtitle = stringResource(currentScreen.titleRes))
                isHistoryRoute -> AppBackTopBar(
                    title = stringResource(Screen.History.titleRes),
                    onBack = { navController.popBackStack() }
                )
            }
        },
        bottomBar = {
            if (isTopLevelRoute) {
                AppBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { screen ->
                        if (screen == Screen.Scan) {
                            navController.navigateToScan()
                        } else {
                            navController.navigateToTopLevel(screen)
                        }
                    }
                )
            }
        },
        content = { innerPadding: PaddingValues ->
            AppNavigation(
                navController = navController,
                contentPadding = if (isTopLevelRoute || isHistoryRoute) innerPadding else PaddingValues(0.dp)
            )
        }
    )
}
