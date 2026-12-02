package com.adrc95.iberia.data.repository

import com.adrc95.iberia.domain.builder.recentFlight
import com.adrc95.iberia.domain.repository.RecentFlightsRepository
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import javax.inject.Inject
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@HiltAndroidTest
class RecentFlightsRepositoryIntegrationTest {
    @get:Rule
    val hiltRule = HiltAndroidRule(this)

    @Inject
    lateinit var repository: RecentFlightsRepository

    @Before
    fun setUp() {
        hiltRule.inject()
    }

    @Test
    fun givenSixFlights_whenSave_thenKeepsTheFiveNewest() = runTest {
        // Given
        (1..6).forEach { index ->
            repository.saveRecentFlight(
                recentFlight {
                    withNumber("IB $index")
                    withQueriedAt(index.toLong())
                },
            )
        }
        // When
        val recent = repository.observeRecentFlights().first()
        // Then
        assertEquals(5, recent.size)
        assertTrue(recent.none { it.number == "IB 1" })
    }

    @Test
    fun givenSavedFlight_whenRemove_thenItIsGone() = runTest {
        // Given
        val flight = recentFlight()
        repository.saveRecentFlight(flight)
        // When
        repository.removeRecentFlight(flight.number, flight.date)
        // Then
        assertTrue(repository.observeRecentFlights().first().none { it.number == flight.number })
    }
}
