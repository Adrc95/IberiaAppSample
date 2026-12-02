package com.adrc95.iberia.data.cache

import com.adrc95.iberia.testing.FixedClock
import java.time.Duration
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TtlCacheTest {
    private val clock = FixedClock()
    private val ttl: Duration = Duration.ofMinutes(5)
    private val madrid = "Madrid"
    private val madridUpdated = "Madrid actualizado"
    private val london = "Londres"

    @Test
    fun `when get with unknown key then returns null`() = runTest {
        // Given
        val cache = TtlCache<String, String>(clock, ttl)

        // When
        val result = cache.get("mad")

        // Then
        assertNull(result)
    }

    @Test
    fun `when value is fresh then returns it`() = runTest {
        // Given
        val cache = TtlCache<String, String>(clock, ttl)
        cache.put("mad", madrid)

        // When
        clock.advanceMinutes(4)
        val result = cache.get("mad")

        // Then
        assertEquals(madrid, result)
    }

    @Test
    fun `when ttl expires then returns null`() = runTest {
        // Given
        val cache = TtlCache<String, String>(clock, ttl)
        cache.put("mad", madrid)

        // When
        clock.advanceMinutes(6)
        val result = cache.get("mad")

        // Then
        assertNull(result)
    }

    @Test
    fun `when value is stored again then refreshes the expiry`() = runTest {
        // Given
        val cache = TtlCache<String, String>(clock, ttl)
        cache.put("mad", madrid)

        // When
        clock.advanceMinutes(4)
        cache.put("mad", madridUpdated)
        clock.advanceMinutes(4)
        val result = cache.get("mad")

        // Then
        assertEquals(madridUpdated, result)
    }

    @Test
    fun `when clear is called then removes every entry`() = runTest {
        // Given
        val cache = TtlCache<String, String>(clock, ttl)
        cache.put("mad", madrid)
        cache.put("lhr", london)

        // When
        cache.clear()

        // Then
        assertNull(cache.get("mad"))
        assertNull(cache.get("lhr"))
    }

    @Test
    fun `when the ttl is exactly reached then keeps the value`() = runTest {
        // Given
        val cache = TtlCache<String, String>(clock, ttl)
        cache.put("mad", madrid)

        // When
        clock.advanceSeconds(ttl.seconds)

        // Then
        assertEquals(madrid, cache.get("mad"))
    }

    @Test
    fun `when one second after the ttl then returns null`() = runTest {
        // Given
        val cache = TtlCache<String, String>(clock, ttl)
        cache.put("mad", madrid)

        // When
        clock.advanceSeconds(ttl.seconds + 1)

        // Then
        assertNull(cache.get("mad"))
    }

    @Test
    fun `when keys are different then keeps entries independent`() = runTest {
        // Given
        val cache = TtlCache<String, String>(clock, ttl)
        cache.put("mad", madrid)
        cache.put("lhr", london)

        // When
        clock.advanceMinutes(3)

        // Then
        assertEquals(madrid, cache.get("mad"))
        assertEquals(london, cache.get("lhr"))
    }
}
