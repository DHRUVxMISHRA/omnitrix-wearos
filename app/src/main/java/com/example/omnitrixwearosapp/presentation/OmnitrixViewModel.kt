package com.example.omnitrixwearosapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.omnitrixwearosapp.data.AlienRepository
import com.example.omnitrixwearosapp.model.Alien
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class OmnitrixMode {
    IDLE,
    SELECTING,
    TRANSFORMING,
    TRANSFORMED,
    RECHARGING,
    RANDOMIZER,
    SELF_DESTRUCT,
    PLAYLIST_EDITOR,
    MASTER_CONTROL
}

enum class OmnitrixTheme {
    PROTOTYPE,
    RECALIBRATED,
    COMPLETED
}

data class OmnitrixUiState(
    val mode: OmnitrixMode = OmnitrixMode.IDLE,
    val theme: OmnitrixTheme = OmnitrixTheme.PROTOTYPE,
    val selectedAlienIndex: Int = 0,
    val transformedAlien: Alien? = null,
    val playlist: List<Alien> = AlienRepository.getPlaylist(),
    val rechargeProgress: Float = 0f,
    val transformationTimeLeft: Int = 0,
    val selfDestructTimeLeft: Int = 60,
    val isAudioEnabled: Boolean = true,
    val isVibrationEnabled: Boolean = true,
    val rechargeTime: Int = 30,
    val transformationDuration: Int = 60
)

class OmnitrixViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(OmnitrixUiState())
    val uiState: StateFlow<OmnitrixUiState> = _uiState.asStateFlow()

    private var countdownJob: Job? = null

    fun setMode(mode: OmnitrixMode) {
        _uiState.value = _uiState.value.copy(mode = mode)
        if (mode == OmnitrixMode.RECHARGING) {
            startRecharge()
        } else if (mode == OmnitrixMode.TRANSFORMED) {
            startTransformationCountdown()
        }
    }

    fun selectNextAlien() {
        val nextIndex = (_uiState.value.selectedAlienIndex + 1) % _uiState.value.playlist.size
        _uiState.value = _uiState.value.copy(selectedAlienIndex = nextIndex)
    }

    fun selectPreviousAlien() {
        val prevIndex = if (_uiState.value.selectedAlienIndex > 0) {
            _uiState.value.selectedAlienIndex - 1
        } else {
            _uiState.value.playlist.size - 1
        }
        _uiState.value = _uiState.value.copy(selectedAlienIndex = prevIndex)
    }

    fun transform() {
        val selectedAlien = _uiState.value.playlist[_uiState.value.selectedAlienIndex]
        _uiState.value = _uiState.value.copy(
            mode = OmnitrixMode.TRANSFORMING,
            transformedAlien = selectedAlien
        )
        viewModelScope.launch {
            delay(2000) // Transformation animation duration
            setMode(OmnitrixMode.TRANSFORMED)
        }
    }

    private fun startTransformationCountdown() {
        countdownJob?.cancel()
        _uiState.value = _uiState.value.copy(transformationTimeLeft = _uiState.value.transformationDuration)
        countdownJob = viewModelScope.launch {
            while (_uiState.value.transformationTimeLeft > 0) {
                delay(1000)
                _uiState.value = _uiState.value.copy(
                    transformationTimeLeft = _uiState.value.transformationTimeLeft - 1
                )
            }
            setMode(OmnitrixMode.RECHARGING)
        }
    }

    private fun startRecharge() {
        countdownJob?.cancel()
        _uiState.value = _uiState.value.copy(rechargeProgress = 0f)
        countdownJob = viewModelScope.launch {
            val totalSteps = _uiState.value.rechargeTime * 10
            for (i in 1..totalSteps) {
                delay(100)
                _uiState.value = _uiState.value.copy(
                    rechargeProgress = i.toFloat() / totalSteps
                )
            }
            setMode(OmnitrixMode.IDLE)
        }
    }

    fun instantRecharge() {
        countdownJob?.cancel()
        _uiState.value = _uiState.value.copy(rechargeProgress = 1f)
        setMode(OmnitrixMode.IDLE)
    }

    fun handleGestureSequence(sequence: String): Boolean {
        return when (sequence) {
            "LLRLLRLR" -> { _uiState.value = _uiState.value.copy(theme = OmnitrixTheme.PROTOTYPE); true }
            "RRLLRRLL" -> { _uiState.value = _uiState.value.copy(theme = OmnitrixTheme.COMPLETED); true }
            "RLRRLLRL" -> { setMode(OmnitrixMode.PLAYLIST_EDITOR); true }
            "LRRRLLLR" -> { setMode(OmnitrixMode.RANDOMIZER); true }
            "LRLLLRLL" -> { setMode(OmnitrixMode.SELF_DESTRUCT); true }
            "LRLRLLRR" -> { setMode(OmnitrixMode.MASTER_CONTROL); true }
            else -> false
        }
    }
}
