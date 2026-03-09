package com.example.omnitrixwearosapp.presentation.gesture

import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerInputScope
import androidx.compose.ui.input.pointer.pointerInput
import com.example.omnitrixwearosapp.presentation.OmnitrixViewModel

class GestureManager(private val viewModel: OmnitrixViewModel) {
    private var currentSequence = ""
    private var lastGestureTime = 0L
    private val resetDelay = 3000L // Reset sequence if no gesture for 3 seconds

    fun addGesture(gesture: Char) {
        val currentTime = System.currentTimeMillis()
        if (currentTime - lastGestureTime > resetDelay) {
            currentSequence = ""
        }
        currentSequence += gesture
        lastGestureTime = currentTime
        
        // Log for tracking if needed
        // println("Gesture added: $gesture | Sequence: $currentSequence")
        
        if (viewModel.handleGestureSequence(currentSequence)) {
            currentSequence = "" // Reset on success
        }
    }
    
    fun clearSequence() {
        currentSequence = ""
    }
}

fun Modifier.gestureDetector(gestureManager: GestureManager): Modifier = this.pointerInput(Unit) {
    detectDragGestures(
        onDrag = { change, dragAmount ->
            change.consume()
        },
        onDragEnd = {
            // Simplified: detection logic would be more robust in real app
        }
    )
}
