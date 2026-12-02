package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.builder.INBOUND
import com.adrc95.iberia.domain.builder.MADRID
import com.adrc95.iberia.domain.builder.MALAGA
import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.domain.builder.lastSearch
import com.adrc95.iberia.domain.model.FlightLegType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GetFlightSearchCriteriaUseCaseTest {
    private val useCase = GetFlightSearchCriteriaUseCase()

    @Test
    fun `when outbound then keeps origin destination and outbound date`() {
        // When
        val result = useCase(lastSearch(), FlightLegType.Outbound)
        // Then
        assertEquals(MADRID, result.origin)
        assertEquals(MALAGA, result.destination)
        assertEquals(OUTBOUND, result.date)
    }

    @Test
    fun `when return then swaps airports and uses the inbound date`() {
        // When
        val result = useCase(lastSearch(), FlightLegType.Return)
        // Then
        assertEquals(MALAGA, result.origin)
        assertEquals(MADRID, result.destination)
        assertEquals(INBOUND, result.date)
    }

    @Test
    fun `when the inbound date is missing then the return criteria is incomplete`() {
        // Given
        val search = lastSearch { withInboundDate(null) }
        // When
        val result = useCase(search, FlightLegType.Return)
        // Then
        assertTrue(result.isIncomplete)
    }

    @Test
    fun `when origin destination and date are present then the criteria is complete`() {
        // When
        val result = useCase(lastSearch(), FlightLegType.Outbound)
        // Then
        assertFalse(result.isIncomplete)
    }
}
