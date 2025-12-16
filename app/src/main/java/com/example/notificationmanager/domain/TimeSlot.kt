package com.example.notificationmanager.domain

import java.time.LocalTime


enum class TimeSlot(
    val displayName: String,
    val startTime: LocalTime,
    val endTime: LocalTime
) {
    MORNING(
        displayName = "Morning",
        startTime = LocalTime.of(9, 0),
        endTime = LocalTime.of(9, 15)
    ),
    AFTERNOON(
        displayName = "Afternoon",
        startTime = LocalTime.of(13, 0),
        endTime = LocalTime.of(13, 15)
    ),
    EVENING(
        displayName = "Evening",
        startTime = LocalTime.of(17, 0),
        endTime = LocalTime.of(17, 15)
    ),
    NIGHT(
        displayName = "Night",
        startTime = LocalTime.of(22, 45),
        endTime = LocalTime.of(22, 50)
    );


    fun isInTimeSlot(time: LocalTime): Boolean {
        return !time.isBefore(startTime) && !time.isAfter(endTime)
    }

    companion object {
        fun getCurrentTimeSlot(time: LocalTime): TimeSlot? {
            return entries.firstOrNull { it.isInTimeSlot(time) }
        }
    }
}

