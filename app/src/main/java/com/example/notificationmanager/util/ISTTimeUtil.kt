package com.example.notificationmanager.util

import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZonedDateTime

/**
 * Utility object for Indian Standard Time (IST) operations
 */
object ISTTimeUtil {

    private const val IST_ZONE_ID = "Asia/Kolkata"

    /**
     * Returns the ZoneId for Indian Standard Time
     */
    fun getISTZoneId(): ZoneId = ZoneId.of(IST_ZONE_ID)

    /**
     * Returns the current ZonedDateTime in IST
     */
    fun getCurrentISTDateTime(): ZonedDateTime {
        return ZonedDateTime.now(getISTZoneId())
    }

    /**
     * Returns the current LocalDate in IST
     */
    fun getCurrentISTDate(): LocalDate {
        return getCurrentISTDateTime().toLocalDate()
    }

    /**
     * Returns the current LocalTime in IST
     */
    fun getCurrentISTTime(): LocalTime {
        return getCurrentISTDateTime().toLocalTime()
    }

    /**
     * Formats the current date to a string key for DataStore
     * Format: yyyy-MM-dd
     */
    fun getCurrentDateKey(): String {
        return getCurrentISTDate().toString()
    }
}

