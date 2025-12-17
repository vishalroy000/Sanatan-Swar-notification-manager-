package com.example.notificationmanager.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun InAppMessageScreen(
    modifier: Modifier = Modifier,
    viewModel: MessageViewModel = viewModel(
        factory = MessageViewModelFactory(LocalContext.current.applicationContext)
    )
) {
    val messageState by viewModel.messageState.collectAsState()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        // Main content area
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Automatic Message System", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(36.dp))
            Text("Messages will appear automatically at scheduled times")
            Spacer(modifier = Modifier.height(32.dp))
            Button(onClick = { viewModel.clearAllState() }) {
                Text("Clear All Message History (Testing)")
            }
        }

        // Auto-showing message card
        messageState?.let { timeSlot ->
            InAppMessageCard(
                timeSlot = timeSlot,
                isVisible = true,
                onDismiss = { viewModel.dismissMessage() }
            )
        }
    }
}
