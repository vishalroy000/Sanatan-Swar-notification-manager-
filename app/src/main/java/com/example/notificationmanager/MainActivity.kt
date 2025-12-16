package com.example.notificationmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.notificationmanager.data.MessageStateDataStore
import com.example.notificationmanager.ui.InAppMessageScreen
import com.example.notificationmanager.ui.InAppMessageViewModelFactory
import com.example.notificationmanager.ui.theme.NotificationManagerTheme
import android.util.Log
import com.example.notificationmanager.util.ISTTimeUtil
import com.example.notificationmanager.domain.TimeSlot

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Debug logging
        logCurrentTimeAndSlot()

        // Initialize DataStore
        val messageStateDataStore = MessageStateDataStore(applicationContext)

        // Create ViewModel Factory
        val viewModelFactory = InAppMessageViewModelFactory(messageStateDataStore)

        setContent {
            NotificationManagerTheme {
                val viewModel = viewModel(
                    factory = viewModelFactory,
                    modelClass = com.example.notificationmanager.ui.InAppMessageViewModel::class.java
                )

                InAppMessageScreen(viewModel = viewModel)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // Log time info whenever app is resumed
        logCurrentTimeAndSlot()
    }

    private fun logCurrentTimeAndSlot() {
        try {
            val currentTime = ISTTimeUtil.getCurrentISTTime()
            val currentDate = ISTTimeUtil.getCurrentDateKey()
            val currentSlot = TimeSlot.getCurrentTimeSlot(currentTime)

            Log.d("MainActivity", "=== TIME SLOT DEBUG ===")
            Log.d("MainActivity", "Current IST Time: $currentTime")
            Log.d("MainActivity", "Current Date: $currentDate")
            Log.d("MainActivity", "Current Time Slot: ${currentSlot?.displayName ?: "NONE"}")

            if (currentSlot != null) {
                Log.d("MainActivity", "Slot Time Range: ${currentSlot.startTime} - ${currentSlot.endTime}")
            } else {
                Log.d("MainActivity", "Time slots:")
                TimeSlot.entries.forEach { slot ->
                    Log.d("MainActivity", "  ${slot.displayName}: ${slot.startTime} - ${slot.endTime}")
                }
            }
            Log.d("MainActivity", "====================")
        } catch (e: Exception) {
            Log.e("MainActivity", "Error logging time info", e)
        }
    }
}

