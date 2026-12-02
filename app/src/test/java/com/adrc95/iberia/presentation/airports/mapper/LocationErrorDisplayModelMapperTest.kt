package com.adrc95.iberia.presentation.airports.mapper

import com.adrc95.iberia.domain.model.LocationResult
import com.adrc95.iberia.presentation.airports.model.LocationErrorDisplayModel
import org.junit.Assert.assertEquals
import org.junit.Test

class LocationErrorDisplayModelMapperTest {
    @Test
    fun `given a denied permission when mapping then maps it`() {
        // Then
        assertEquals(
            LocationErrorDisplayModel.PermissionDenied,
            LocationResult.PermissionDenied.toErrorDisplayModel(),
        )
    }

    @Test
    fun `given a disabled location when mapping then maps it`() {
        // Then
        assertEquals(
            LocationErrorDisplayModel.Disabled,
            LocationResult.Disabled.toErrorDisplayModel(),
        )
    }

    @Test
    fun `given an unavailable location when mapping then maps it`() {
        // Then
        assertEquals(
            LocationErrorDisplayModel.Unavailable,
            LocationResult.Unavailable.toErrorDisplayModel(),
        )
    }
}
