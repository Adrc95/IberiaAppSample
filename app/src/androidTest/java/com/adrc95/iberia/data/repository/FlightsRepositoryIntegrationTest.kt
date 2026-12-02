package com.adrc95.iberia.data.repository

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.repository.FlightRepository
import com.adrc95.iberia.mockwebserver.MockWebServerRule
import com.adrc95.iberia.testing.extension.readJsonAsset
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import javax.inject.Inject
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class FlightsRepositoryIntegrationTest {
    @get:Rule(order = 0)
    val mockWebServerRule = MockWebServerRule()

    @get:Rule(order = 1)
    val hiltRule = HiltAndroidRule(this)

    @Inject
    lateinit var repository: FlightRepository

    @Before
    fun setUp() {
        hiltRule.inject()
    }

    @Test
    fun givenSameRouteAndDate_whenSearchTwice_thenOnlyOneBatchOfRequestsIsSent() = runTest {
        // Given
        val origin = "MAD"
        val destination = "AGP"
        enqueueFlights()
        enqueueFlights()
        // When
        repository.searchFlights(origin, destination, OUTBOUND)
        repository.searchFlights(origin, destination, OUTBOUND)
        // Then
        assertEquals(2, mockWebServerRule.server.requestCount)
    }

    @Test
    fun givenTwoWindows_whenSearch_thenMergesTheirFlights() = runTest {
        // Given
        val origin = "MAD"
        val destination = "AGP"
        enqueueFlights()
        enqueueFlights(flightsJson().replace("IB 3137", "IB 3138"))
        // When
        val result = repository.searchFlights(origin, destination, OUTBOUND) as Result.Success
        // Then
        assertEquals(listOf("IB 3137", "IB 3138"), result.data.map { it.number })
    }

    private fun enqueueFlights(body: String = flightsJson()) {
        mockWebServerRule.server.enqueue(
            MockResponse()
                .setResponseCode(200)
                .setHeader("Content-Type", "application/json")
                .setBody(body),
        )
    }

    private fun flightsJson() = "flights_departures.json".readJsonAsset()
}
