package com.example.omnitrixwearosapp.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material3.Text
import com.example.omnitrixwearosapp.model.Alien

@Composable
fun AlienDial(
    selectedAlien: Alien,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // Simple Placeholder for now, will expand to rotating silhouettes
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(120.dp)
                    // .background(Color.DarkGray, CircleShape) // Add if needed
            ) {
                // Future: Silhouette Image
                Text(
                    text = "???",
                    color = Color(0xFF00FF00),
                    fontSize = 24.sp,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = selectedAlien.name.uppercase(),
                color = Color(0xFF00FF00),
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
    }
}
