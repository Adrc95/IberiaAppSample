package com.adrc95.iberia.testing

import java.time.Clock
import java.time.Duration
import java.time.Instant
import java.time.ZoneId
import java.time.ZoneOffset

class FixedClock(private var instant: Instant = Instant.parse("2026-12-02T10:00:00Z")) : Clock() {
    fun advanceMinutes(minutes: Long) {
        instant = instant.plusSeconds(Duration.ofMinutes(minutes).seconds)
    }

    fun advanceSeconds(seconds: Long) {
        instant = instant.plusSeconds(seconds)
    }

    override fun getZone(): ZoneOffset = ZoneOffset.UTC

    override fun withZone(zone: ZoneId): Clock = this

    override fun instant(): Instant = instant
}
