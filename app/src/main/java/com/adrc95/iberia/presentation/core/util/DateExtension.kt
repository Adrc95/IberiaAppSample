package com.adrc95.iberia.presentation.core.util

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale

private val deviceLocale: Locale
    get() = Locale.getDefault()

fun LocalDate.shortDate(): String {
    val month =
        month
            .getDisplayName(TextStyle.SHORT, deviceLocale)
            .removeSuffix(".")
            .replaceFirstChar { it.titlecase(deviceLocale) }
    return "%02d %s".format(dayOfMonth, month)
}

fun LocalDate.dayMonthLong(): String {
    val month =
        month
            .getDisplayName(TextStyle.FULL, deviceLocale)
            .replaceFirstChar { it.titlecase(deviceLocale) }
    return "%02d %s".format(dayOfMonth, month)
}

fun LocalDate.longDate(): String {
    val weekday =
        dayOfWeek
            .getDisplayName(TextStyle.FULL, deviceLocale)
            .replaceFirstChar { it.titlecase(deviceLocale) }
    return "$weekday, $year"
}

fun YearMonth.monthName(): String = month
    .getDisplayName(TextStyle.FULL, deviceLocale)
    .replaceFirstChar { it.titlecase(deviceLocale) }

fun DayOfWeek.weekdayLetter(): String = getDisplayName(TextStyle.NARROW, deviceLocale).uppercase(deviceLocale)

fun LocalDate.weekdayShort(): String = dayOfWeek
    .getDisplayName(TextStyle.SHORT, deviceLocale)
    .removeSuffix(".")
    .replaceFirstChar { it.titlecase(deviceLocale) }
