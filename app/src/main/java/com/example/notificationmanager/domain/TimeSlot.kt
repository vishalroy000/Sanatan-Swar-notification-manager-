package com.example.notificationmanager.domain

import com.example.notificationmanager.util.ISTTimeUtil
import java.time.LocalTime

enum class TimeSlot(
    val displayName: String,
    val startTime: LocalTime,
    val endTime: LocalTime
) {
    SLOT_1("Morning Slot 1", LocalTime.of(9, 0), LocalTime.of(9, 10)),
    SLOT_2("Morning Slot 2", LocalTime.of(10, 25), LocalTime.of(10, 30)),
    SLOT_3("Morning Slot 3", LocalTime.of(2, 40), LocalTime.of(9, 50)),
    SLOT_4("Afternoon Slot 1", LocalTime.of(14, 0), LocalTime.of(14, 10)),
    SLOT_5("Afternoon Slot 2", LocalTime.of(14, 10), LocalTime.of(14, 20)),
    SLOT_6("Evening Slot 1", LocalTime.of(18, 0), LocalTime.of(18, 10)),
    SLOT_7("Evening Slot 2", LocalTime.of(18, 10), LocalTime.of(18, 20)),
    SLOT_8("Night Slot", LocalTime.of(23, 50), LocalTime.of(23, 59));

    companion object {
        fun getCurrentTimeSlot(): TimeSlot? {
            val currentTime = ISTTimeUtil.getCurrentISTTime()
            return entries.find { slot ->
                !currentTime.isBefore(slot.startTime) && currentTime.isBefore(slot.endTime)
            }
        }

        fun getCurrentISTTime(): LocalTime {
            return ISTTimeUtil.getCurrentISTTime()
        }
    }
}
