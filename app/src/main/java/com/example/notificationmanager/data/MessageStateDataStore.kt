package com.example.notificationmanager.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import com.example.notificationmanager.domain.TimeSlot
import com.example.notificationmanager.util.ISTTimeUtil
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "message_state_prefs")

class MessageStateDataStore(private val context: Context) {

    private fun getMessageKey(timeSlot: TimeSlot, date: String): Preferences.Key<Boolean> {
        return booleanPreferencesKey("message_shown_${timeSlot.name}_$date")
    }

    fun isMessageShown(timeSlot: TimeSlot): Flow<Boolean> {
        val today = ISTTimeUtil.getCurrentDateKey()
        return isMessageShownForDate(timeSlot, today)
    }

    fun isMessageShownForDate(timeSlot: TimeSlot, date: String): Flow<Boolean> {
        return context.dataStore.data.map { preferences ->
            preferences[getMessageKey(timeSlot, date)] ?: false
        }
    }

    suspend fun markMessageAsShown(timeSlot: TimeSlot) {
        val today = ISTTimeUtil.getCurrentDateKey()
        markMessageAsShownForDate(timeSlot, today)
    }

    suspend fun markMessageAsShownForDate(timeSlot: TimeSlot, date: String) {
        context.dataStore.edit { preferences ->
            preferences[getMessageKey(timeSlot, date)] = true
        }
    }

    suspend fun clearAllMessageState() {
        context.dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}
