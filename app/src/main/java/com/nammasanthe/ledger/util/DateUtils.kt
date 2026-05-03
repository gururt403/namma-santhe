package com.nammasanthe.ledger.util

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

object DateUtils {
    fun todayRangeMillis(): Pair<Long, Long> {
        val zone = ZoneId.systemDefault()
        val today: LocalDate = LocalDate.now(zone)
        val start = today.atStartOfDay(zone).toInstant().toEpochMilli()
        val end = today.plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli() - 1
        return start to end
    }

    fun formatDateTime(timestamp: Long): String {
        val instant = Instant.ofEpochMilli(timestamp)
        val zone = ZoneId.systemDefault()
        val dateTime = instant.atZone(zone)
        val day = dateTime.dayOfMonth.toString().padStart(2, '0')
        val month = dateTime.monthValue.toString().padStart(2, '0')
        val hour = dateTime.hour.toString().padStart(2, '0')
        val minute = dateTime.minute.toString().padStart(2, '0')
        return "$day/$month ${hour}:$minute"
    }
}
