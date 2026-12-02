package com.adrc95.iberia.framework.location.mapper

import android.location.Location
import io.mockk.every
import io.mockk.mockk
import org.junit.Assert.assertEquals
import org.junit.Test

class LocationMapperTest {
    @Test
    fun `given an android location when mapping then keeps the coordinates`() {
        // Given
        val location = mockk<Location>()
        every { location.latitude } returns 42.4606
        every { location.longitude } returns -2.3201
        // When
        val result = location.toDomain()
        // Then
        assertEquals(42.4606, result.latitude, 0.0)
        assertEquals(-2.3201, result.longitude, 0.0)
    }
}
