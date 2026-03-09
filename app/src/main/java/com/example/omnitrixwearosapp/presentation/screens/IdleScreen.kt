package com.example.omnitrixwearosapp.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.rotary.onRotaryScrollEvent
import com.example.omnitrixwearosapp.presentation.OmnitrixMode
import com.example.omnitrixwearosapp.presentation.OmnitrixViewModel
import com.example.omnitrixwearosapp.presentation.components.AlienDial
import com.example.omnitrixwearosapp.presentation.components.OmnitrixCore
import com.example.omnitrixwearosapp.presentation.gesture.GestureManager

import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex

@Composable
fun IdleScreen(viewModel: OmnitrixViewModel, gestureManager: GestureManager) {
    val uiState by viewModel.uiState.collectAsState()
    val focusRequester = remember { FocusRequester() }
    var showDevMenu by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .onRotaryScrollEvent {
                if (uiState.mode == OmnitrixMode.SELECTING) {
                    if (it.verticalScrollPixels > 0) viewModel.selectNextAlien()
                    else viewModel.selectPreviousAlien()
                    true
                } else false
            }
            .focusRequester(focusRequester)
            .focusable()
            .pointerInput(Unit) {
                var totalDragX = 0f
                detectDragGestures(
                    onDragStart = { totalDragX = 0f },
                    onDrag = { change, dragAmount -> 
                        change.consume()
                        totalDragX += dragAmount.x
                    },
                    onDragEnd = {
                        if (totalDragX > 100f) gestureManager.addGesture('R')
                        else if (totalDragX < -100f) gestureManager.addGesture('L')
                    }
                )
            }
            .combinedClickable(
                onClick = {
                    if (uiState.mode == OmnitrixMode.IDLE) {
                        viewModel.setMode(OmnitrixMode.SELECTING)
                    } else if (uiState.mode == OmnitrixMode.SELECTING) {
                        viewModel.transform()
                    }
                },
                onDoubleClick = {
                    if (uiState.mode == OmnitrixMode.RECHARGING) {
                        viewModel.instantRecharge()
                    }
                },
                onLongClick = {
                    showDevMenu = !showDevMenu
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        when (uiState.mode) {
            OmnitrixMode.IDLE -> OmnitrixCore(mode = OmnitrixMode.IDLE)
            OmnitrixMode.SELECTING -> AlienDial(
                selectedAlien = uiState.playlist[uiState.selectedAlienIndex]
            )
            OmnitrixMode.TRANSFORMING -> OmnitrixCore(mode = OmnitrixMode.TRANSFORMING)
            OmnitrixMode.TRANSFORMED -> AlienDial(selectedAlien = uiState.transformedAlien!!)
            OmnitrixMode.RECHARGING -> OmnitrixCore(
                mode = OmnitrixMode.RECHARGING,
                rechargeProgress = uiState.rechargeProgress
            )
            else -> OmnitrixCore(mode = OmnitrixMode.IDLE)
        }

        if (showDevMenu) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.8f))
                    .zIndex(10f)
                    .clickable { showDevMenu = false },
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    androidx.wear.compose.material3.Text(
                        "DEV MENU", 
                        color = Color.Green, 
                        fontWeight = FontWeight.Bold,
                        style = androidx.compose.ui.text.TextStyle(fontSize = 14.sp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    androidx.wear.compose.material3.Button(onClick = { 
                        viewModel.setMode(OmnitrixMode.SELF_DESTRUCT)
                        showDevMenu = false 
                    }) {
                        androidx.wear.compose.material3.Text("Self Destruct", fontSize = 10.sp)
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    androidx.wear.compose.material3.Button(onClick = { 
                        viewModel.setMode(OmnitrixMode.RANDOMIZER)
                        showDevMenu = false 
                    }) {
                        androidx.wear.compose.material3.Text("Randomizer", fontSize = 10.sp)
                    }
                }
            }
        }
    }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }
}
