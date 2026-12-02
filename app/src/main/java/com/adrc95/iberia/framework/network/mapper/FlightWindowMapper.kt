package com.adrc95.iberia.framework.network.mapper

import com.adrc95.iberia.framework.network.NetworkConstants.FLIGHT_WINDOW_HOURS
import com.adrc95.iberia.framework.network.NetworkConstants.HOURS_PER_DAY
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter

private val windowFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm")

fun LocalDate.toApiWindows(): List<Pair<String, String>> = (0 until HOURS_PER_DAY step FLIGHT_WINDOW_HOURS).map { start ->
    atHour(start).toApiValue() to atHour(start + FLIGHT_WINDOW_HOURS).toApiValue()
}

private fun LocalDate.atHour(hour: Int): LocalDateTime = LocalDateTime
    .of(this, LocalTime.MIDNIGHT)
    .plusHours(hour.toLong())

private fun LocalDateTime.toApiValue(): String = format(windowFormatter)
