package com.example.notificationmanager.domain

import com.example.notificationmanager.data.MessageStateDataStore
import com.example.notificationmanager.util.ISTTimeUtil

class DismissMessageUseCase(
    private val messageStateDataStore: MessageStateDataStore
) {

    suspend operator fun invoke(timeSlot: TimeSlot) {
        val currentDate = ISTTimeUtil.getCurrentDateKey()
        messageStateDataStore.markMessageAsShown(timeSlot, currentDate)
    }
}

