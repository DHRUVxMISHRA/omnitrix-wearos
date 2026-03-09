package com.example.omnitrixwearosapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.wear.compose.navigation.SwipeDismissableNavHost
import androidx.wear.compose.navigation.composable
import androidx.wear.compose.navigation.rememberSwipeDismissableNavController
import com.example.omnitrixwearosapp.presentation.OmnitrixMode
import com.example.omnitrixwearosapp.presentation.OmnitrixViewModel
import com.example.omnitrixwearosapp.presentation.gesture.GestureManager
import com.example.omnitrixwearosapp.presentation.screens.*

sealed class Screen(val route: String) {
    object Main : Screen("main")
    object Playlist : Screen("playlist")
    object Randomizer : Screen("randomizer")
    object MasterControl : Screen("master_control")
}

@Composable
fun OmnitrixNavigation(
    viewModel: OmnitrixViewModel,
    gestureManager: GestureManager,
    navController: NavHostController = rememberSwipeDismissableNavController()
) {
    val uiState by viewModel.uiState.collectAsState()

    SwipeDismissableNavHost(
        navController = navController,
        startDestination = Screen.Main.route
    ) {
        composable(Screen.Main.route) {
            when (uiState.mode) {
                OmnitrixMode.SELF_DESTRUCT -> SelfDestructScreen(viewModel)
                else -> IdleScreen(viewModel, gestureManager)
            }
        }
        composable(Screen.Playlist.route) {
            PlaylistScreen(viewModel)
        }
        composable(Screen.Randomizer.route) {
            RandomizerScreen(viewModel)
        }
        // Add Master Control etc.
    }
}
