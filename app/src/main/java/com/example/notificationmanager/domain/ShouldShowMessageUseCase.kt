package com.example.notificationmanager.domain

import com.example.notificationmanager.data.MessageStateDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ShouldShowMessageUseCase(
    private val dataStore: MessageStateDataStore
) {
    operator fun invoke(): Flow<TimeSlot?> {
        val currentSlot = TimeSlot.getCurrentTimeSlot()

        return if (currentSlot != null) {
            dataStore.isMessageShown(currentSlot).map { isShown ->
                if (!isShown) currentSlot else null
            }
        } else {
            kotlinx.coroutines.flow.flowOf(null)
        }
    }
}
