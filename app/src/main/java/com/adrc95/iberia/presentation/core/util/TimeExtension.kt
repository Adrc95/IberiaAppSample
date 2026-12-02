package com.adrc95.iberia.presentation.core.util

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

private val clockFormatter: DateTimeFormatter
    get() = DateTimeFormatter.ofPattern("HH:mm", Locale.getDefault())

fun Long.toClockLabel(): String = clockFormatter.format(
    Instant.ofEpochMilli(this).atZone(ZoneId.systemDefault()),
)
