package com.adrc95.iberia.data.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class CoordinatesKeyTest {
    @Test
    fun `when coordinates are close then they share the same key`() {
        // Given
        val first = CoordinatesKey(latitude = 42.4606, longitude = -2.3201)
        val second = CoordinatesKey(latitude = 42.4611, longitude = -2.3199)
        // Then
        assertEquals(first, second)
    }

    @Test
    fun `when coordinates are far apart then the keys differ`() {
        // Given
        val logrono = CoordinatesKey(latitude = 42.4606, longitude = -2.3201)
        val madrid = CoordinatesKey(latitude = 40.4722, longitude = -3.5608)
        // Then
        assertNotEquals(logrono, madrid)
    }

    @Test
    fun `when building the key then rounds to the configured accuracy`() {
        // When
        val key = CoordinatesKey(latitude = 42.4606, longitude = -2.3201)
        // Then
        assertEquals(4246, key.latitude)
        assertEquals(-232, key.longitude)
    }
}
