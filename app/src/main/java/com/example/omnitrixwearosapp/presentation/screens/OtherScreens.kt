package com.example.omnitrixwearosapp.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material3.*
import com.example.omnitrixwearosapp.presentation.OmnitrixViewModel

@Composable
fun PlaylistScreen(viewModel: OmnitrixViewModel) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Playlist Editor", color = Color(0xFF00FF00))
        // Future: LazyColumn for alien management
    }
}

@Composable
fun RandomizerScreen(viewModel: OmnitrixViewModel) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Randomizer", color = Color(0xFF00FF00))
        // Future: Spinning animation
    }
}
