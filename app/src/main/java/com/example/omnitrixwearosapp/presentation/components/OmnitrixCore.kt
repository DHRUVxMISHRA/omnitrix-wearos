package com.example.omnitrixwearosapp.presentation.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import com.example.omnitrixwearosapp.presentation.OmnitrixMode
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun OmnitrixCore(
    mode: OmnitrixMode,
    modifier: Modifier = Modifier,
    rechargeProgress: Float = 0f
) {
    val infiniteTransition = rememberInfiniteTransition(label = "coreGlow")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowAlpha"
    )

    val coreColor = when (mode) {
        OmnitrixMode.IDLE, OmnitrixMode.SELECTING -> Color(0xFF00FF00)
        OmnitrixMode.TRANSFORMING, OmnitrixMode.TRANSFORMED -> Color(0xFF00FF00)
        OmnitrixMode.RECHARGING -> Color(0xFFFF4500)
        OmnitrixMode.SELF_DESTRUCT -> Color.Red
        else -> Color(0xFF00FF00)
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val center = Offset(size.width / 2, size.height / 2)
        val radius = size.minDimension / 2.5f

        // Outer Ring
        drawCircle(
            color = Color.DarkGray,
            radius = radius + 20f,
            center = center,
            style = Stroke(width = 10f)
        )

        // Glow
        drawCircle(
            color = coreColor.copy(alpha = glowAlpha * 0.3f),
            radius = radius + 15f,
            center = center
        )

        // Main Symbol (Hourglass shape)
        val path = Path().apply {
            moveTo(center.x - radius * 0.7f, center.y - radius * 0.7f)
            lineTo(center.x + radius * 0.7f, center.y - radius * 0.7f)
            lineTo(center.x - radius * 0.7f, center.y + radius * 0.7f)
            lineTo(center.x + radius * 0.7f, center.y + radius * 0.7f)
            close()
        }

        if (mode == OmnitrixMode.RECHARGING) {
            // Drawn partial hourglass for recharge
            drawPath(path, color = Color.Gray)
            // Progress overlay could be added here
        } else {
            drawPath(path, color = coreColor)
        }

        // Additional tech lines
        for (i in 0..3) {
            val angle = i * PI.toFloat() / 2
            val start = Offset(
                center.x + (radius + 10f) * cos(angle),
                center.y + (radius + 10f) * sin(angle)
            )
            val end = Offset(
                center.x + (radius + 30f) * cos(angle),
                center.y + (radius + 30f) * sin(angle)
            )
            drawLine(Color.Gray, start, end, strokeWidth = 5f)
        }
    }
}
