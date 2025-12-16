package com.example.notificationmanager.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.notificationmanager.data.MessageStateDataStore
import com.example.notificationmanager.domain.DismissMessageUseCase
import com.example.notificationmanager.domain.ShouldShowMessageUseCase

class InAppMessageViewModelFactory(
    private val messageStateDataStore: MessageStateDataStore
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(InAppMessageViewModel::class.java)) {
            val shouldShowMessageUseCase = ShouldShowMessageUseCase(messageStateDataStore)
            val dismissMessageUseCase = DismissMessageUseCase(messageStateDataStore)

            return InAppMessageViewModel(
                shouldShowMessageUseCase = shouldShowMessageUseCase,
                dismissMessageUseCase = dismissMessageUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

