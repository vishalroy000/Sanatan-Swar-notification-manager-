package com.example.notificationmanager.domain

import android.util.Log
import com.example.notificationmanager.data.MessageStateDataStore
import com.example.notificationmanager.util.ISTTimeUtil
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ShouldShowMessageUseCase(
    private val messageStateDataStore: MessageStateDataStore
) {

    operator fun invoke(): Flow<MessageDisplayState> = flow {
        // Get FRESH time and date on each invocation
        val currentTime = ISTTimeUtil.getCurrentISTTime()
        val currentDate = ISTTimeUtil.getCurrentDateKey()
        val currentTimeSlot = TimeSlot.getCurrentTimeSlot(currentTime)

        Log.d("ShouldShowMessageUseCase", "Checking message display status")
        Log.d("ShouldShowMessageUseCase", "Current IST Time: $currentTime")
        Log.d("ShouldShowMessageUseCase", "Current Date: $currentDate")
        Log.d("ShouldShowMessageUseCase", "Current Time Slot: ${currentTimeSlot?.displayName ?: "NONE"}")

        if (currentTimeSlot != null) {
            Log.d("ShouldShowMessageUseCase", "In time slot: ${currentTimeSlot.displayName} (${currentTimeSlot.startTime} - ${currentTimeSlot.endTime})")

            // Check if message was already shown
            messageStateDataStore.isMessageShown(currentTimeSlot, currentDate).collect { isShown ->
                Log.d("ShouldShowMessageUseCase", "Message already shown: $isShown")

                if (isShown) {
                    emit(MessageDisplayState.DoNotShow)
                } else {
                    Log.d("ShouldShowMessageUseCase", "Emitting SHOW state")
                    emit(MessageDisplayState.Show(currentTimeSlot))
                }
            }
        } else {
            Log.d("ShouldShowMessageUseCase", "Not in any time slot")
            // Not in any time slot
            emit(MessageDisplayState.DoNotShow)
        }
    }
}

sealed class MessageDisplayState {
    data class Show(val timeSlot: TimeSlot) : MessageDisplayState()
    object DoNotShow : MessageDisplayState()
}

