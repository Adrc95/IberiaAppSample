package com.adrc95.iberia.data.cache

import java.time.Clock
import java.time.Duration
import java.time.Instant
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class TtlCache<K, V>(
    private val clock: Clock,
    private val ttl: Duration,
) {
    private data class Entry<V>(
        val value: V,
        val expiresAt: Instant,
    )

    private val mutex = Mutex()
    private val entries = mutableMapOf<K, Entry<V>>()

    suspend fun get(key: K): V? = mutex.withLock {
        val entry = entries[key] ?: return@withLock null
        if (clock.instant().isAfter(entry.expiresAt)) {
            entries.remove(key)
            null
        } else {
            entry.value
        }
    }

    suspend fun put(
        key: K,
        value: V,
    ) {
        mutex.withLock {
            entries[key] = Entry(value, clock.instant().plus(ttl))
        }
    }

    suspend fun clear() {
        mutex.withLock { entries.clear() }
    }
}
