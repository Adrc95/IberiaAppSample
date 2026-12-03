package com.adrc95.iberia.presentation.core.util

import com.adrc95.iberia.presentation.core.PresentationConstants.SPANISH_LANGUAGE_CODE
import com.adrc95.iberia.presentation.core.PresentationConstants.SPANISH_LOCALE_TAG
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale

val appLocale: Locale
    get() =
        if (Locale.getDefault().language == SPANISH_LANGUAGE_CODE) {
            Locale.forLanguageTag(SPANISH_LOCALE_TAG)
        } else {
            Locale.ENGLISH
        }

fun LocalDate.shortDate(): String {
    val month =
        month
            .getDisplayName(TextStyle.SHORT, appLocale)
            .removeSuffix(".")
            .replaceFirstChar { it.titlecase(appLocale) }
    return "%02d %s".format(dayOfMonth, month)
}

fun LocalDate.dayMonthLong(): String {
    val month =
        month
            .getDisplayName(TextStyle.FULL, appLocale)
            .replaceFirstChar { it.titlecase(appLocale) }
    return "%02d %s".format(dayOfMonth, month)
}

fun LocalDate.longDate(): String {
    val weekday =
        dayOfWeek
            .getDisplayName(TextStyle.FULL, appLocale)
            .replaceFirstChar { it.titlecase(appLocale) }
    return "$weekday, $year"
}

fun YearMonth.monthName(): String = month
    .getDisplayName(TextStyle.FULL, appLocale)
    .replaceFirstChar { it.titlecase(appLocale) }

fun DayOfWeek.weekdayLetter(): String = getDisplayName(TextStyle.NARROW, appLocale).uppercase(appLocale)

fun LocalDate.weekdayShort(): String = dayOfWeek
    .getDisplayName(TextStyle.SHORT, appLocale)
    .removeSuffix(".")
    .replaceFirstChar { it.titlecase(appLocale) }
