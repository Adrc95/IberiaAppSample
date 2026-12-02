package com.adrc95.iberia.framework.network.datasource

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.adrc95.iberia.data.datasource.FlightRemoteDataSource
import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.mockwebserver.MockWebServerRule
import com.adrc95.iberia.testing.extension.readJsonAsset
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import javax.inject.Inject
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class FlightRemoteDataSourceTest {
    @get:Rule(order = 0)
    val mockWebServerRule = MockWebServerRule()

    @get:Rule(order = 1)
    val hiltRule = HiltAndroidRule(this)

    @Inject
    lateinit var dataSource: FlightRemoteDataSource

    @Before
    fun setUp() {
        hiltRule.inject()
    }

    @Test
    fun givenRoute_whenSearch_thenRequestsTwoTwelveHourWindows() = runTest {
        // Given
        val origin = "MAD"
        val destination = "AGP"
        enqueueFlights()
        enqueueFlights()
        // When
        val result = dataSource.searchFlights(origin, destination, OUTBOUND)
        // Then
        assertTrue(result is Result.Success)
        val first = mockWebServerRule.server.takeRequest().requestUrl!!.pathSegments
        val second = mockWebServerRule.server.takeRequest().requestUrl!!.pathSegments
        assertEquals("2026-12-03T00:00", first[first.size - 2])
        assertEquals("2026-12-03T12:00", first.last())
        assertEquals("2026-12-03T12:00", second[second.size - 2])
        assertEquals("2026-12-04T00:00", second.last())
    }

    @Test
    fun givenFlights_whenSearch_thenKeepsOnlyTheRequestedDestination() = runTest {
        // Given
        val origin = "MAD"
        val destination = "AGP"
        enqueueFlights()
        enqueueFlights()
        // When
        val result = dataSource.searchFlights(origin, destination, OUTBOUND) as Result.Success
        // Then
        assertEquals(2, result.data.size)
        assertTrue(result.data.all { it.arrival.airportIata == destination })
    }

    @Test
    fun givenNoContent_whenSearch_thenReturnsEmptyList() = runTest {
        // Given
        mockWebServerRule.server.enqueue(MockResponse().setResponseCode(204))
        mockWebServerRule.server.enqueue(MockResponse().setResponseCode(204))
        // When
        val result = dataSource.searchFlights("MAD", "AGP", OUTBOUND)
        // Then
        assertTrue(result is Result.Success && result.data.isEmpty())
    }

    @Test
    fun givenRateLimit_whenSearch_thenReturnsRetryAfter() = runTest {
        // Given
        mockWebServerRule.server.enqueue(
            MockResponse()
                .setResponseCode(429)
                .setHeader("Retry-After", "30"),
        )
        // When
        val result = dataSource.searchFlights("MAD", "AGP", OUTBOUND)
        // Then
        assertEquals(Result.Error(AppError.RateLimited(retryAfterSeconds = 30)), result)
    }

    private fun enqueueFlights() {
        mockWebServerRule.server.enqueue(
            MockResponse()
                .setResponseCode(200)
                .setHeader("Content-Type", "application/json")
                .setBody("flights_departures.json".readJsonAsset()),
        )
    }
}
