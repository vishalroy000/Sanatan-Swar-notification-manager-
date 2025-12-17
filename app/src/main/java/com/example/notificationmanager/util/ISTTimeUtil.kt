package com.example.notificationmanager.util

import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZonedDateTime

object ISTTimeUtil {

    private const val IST_ZONE_ID = "Asia/Kolkata"

    fun getISTZoneId(): ZoneId = ZoneId.of(IST_ZONE_ID)


    fun getCurrentISTDateTime(): ZonedDateTime {
        return ZonedDateTime.now(getISTZoneId())
    }
    fun getCurrentISTDate(): LocalDate {
        return getCurrentISTDateTime().toLocalDate()
    }

    fun getCurrentISTTime(): LocalTime {
        return getCurrentISTDateTime().toLocalTime()
    }

    fun getCurrentDateKey(): String {
        return getCurrentISTDate().toString()
    }
}

