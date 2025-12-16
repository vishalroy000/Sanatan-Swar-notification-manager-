package com.example.notificationmanager.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notificationmanager.domain.DismissMessageUseCase
import com.example.notificationmanager.domain.MessageDisplayState
import com.example.notificationmanager.domain.ShouldShowMessageUseCase
import com.example.notificationmanager.domain.TimeSlot
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class InAppMessageViewModel(
    private val shouldShowMessageUseCase: ShouldShowMessageUseCase,
    private val dismissMessageUseCase: DismissMessageUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<InAppMessageUiState>(InAppMessageUiState.Hidden)
    val uiState: StateFlow<InAppMessageUiState> = _uiState.asStateFlow()

    private var checkJob: Job? = null

    init {
        Log.d("InAppMessageViewModel", "ViewModel initialized")
        checkIfMessageShouldShow()
    }

    fun checkIfMessageShouldShow() {
        Log.d("InAppMessageViewModel", "checkIfMessageShouldShow() called")

        // Cancel previous check job if exists
        checkJob?.cancel()

        checkJob = viewModelScope.launch {
            shouldShowMessageUseCase().collect { displayState ->
                Log.d("InAppMessageViewModel", "Display state received: $displayState")

                _uiState.value = when (displayState) {
                    is MessageDisplayState.Show -> {
                        Log.d("InAppMessageViewModel", "Showing message for slot: ${displayState.timeSlot.displayName}")
                        InAppMessageUiState.Visible(displayState.timeSlot)
                    }
                    is MessageDisplayState.DoNotShow -> {
                        Log.d("InAppMessageViewModel", "Not showing message")
                        InAppMessageUiState.Hidden
                    }
                }
            }
        }
    }

    fun onMessageDismissed(timeSlot: TimeSlot) {
        Log.d("InAppMessageViewModel", "Message dismissed for slot: ${timeSlot.displayName}")

        viewModelScope.launch {
            dismissMessageUseCase(timeSlot)
            _uiState.value = InAppMessageUiState.Hidden
            Log.d("InAppMessageViewModel", "Message marked as shown in DataStore")
        }
    }
}

sealed class InAppMessageUiState {
    data class Visible(val timeSlot: TimeSlot) : InAppMessageUiState()
    object Hidden : InAppMessageUiState()
}

