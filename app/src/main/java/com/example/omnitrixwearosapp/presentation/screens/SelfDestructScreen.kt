package com.example.omnitrixwearosapp.presentation.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material3.Text
import com.example.omnitrixwearosapp.presentation.OmnitrixMode
import com.example.omnitrixwearosapp.presentation.OmnitrixViewModel
import com.example.omnitrixwearosapp.presentation.components.OmnitrixCore

@Composable
fun SelfDestructScreen(viewModel: OmnitrixViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    val infiniteTransition = rememberInfiniteTransition(label = "dangerFlash")
    
    // Logical phase for switching modes
    val phase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "phase"
    )

    // Visual background color animation
    val flashColor by infiniteTransition.animateColor(
        initialValue = Color(0xFF8B0000).copy(alpha = 0.5f), // Dark Red for OLED
        targetValue = Color.Black,
        animationSpec = infiniteRepeatable(
            animation = tween(500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "flashColor"
    )

    val isRedPhase = phase > 0.5f

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(flashColor),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "SELF DESTRUCT",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(10.dp))
            
            Text(
                text = "${uiState.selfDestructTimeLeft}s",
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            OmnitrixCore(
                mode = if (isRedPhase) OmnitrixMode.SELF_DESTRUCT else OmnitrixMode.IDLE
            )
        }
    }
}
