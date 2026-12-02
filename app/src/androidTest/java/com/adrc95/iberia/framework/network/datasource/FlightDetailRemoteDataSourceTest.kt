package com.adrc95.iberia.framework.network.datasource

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.adrc95.iberia.data.datasource.FlightDetailRemoteDataSource
import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.domain.builder.flightDetail
import com.adrc95.iberia.domain.builder.flightDetailLeg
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
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class FlightDetailRemoteDataSourceTest {
    @get:Rule(order = 0)
    val mockWebServerRule = MockWebServerRule()

    @get:Rule(order = 1)
    val hiltRule = HiltAndroidRule(this)

    @Inject
    lateinit var dataSource: FlightDetailRemoteDataSource

    @Before
    fun setUp() {
        hiltRule.inject()
    }

    @Test
    fun givenFlight_whenGetDetail_thenMapsTheDetail() = runTest {
        // Given
        val number = "IB 3137"
        enqueueDetail()
        // When
        val result = dataSource.getFlightDetail(number, OUTBOUND) as Result.Success
        // Then
        assertEquals(expectedDetail(), result.data)
    }

    @Test
    fun givenNoContent_whenGetDetail_thenReturnsNull() = runTest {
        // Given
        val number = "IB 3137"
        mockWebServerRule.server.enqueue(MockResponse().setResponseCode(204))
        // When
        val result = dataSource.getFlightDetail(number, OUTBOUND) as Result.Success
        // Then
        assertNull(result.data)
    }

    @Test
    fun givenRateLimit_whenGetDetail_thenReturnsRetryAfter() = runTest {
        // Given
        val number = "IB 3137"
        mockWebServerRule.server.enqueue(
            MockResponse()
                .setResponseCode(429)
                .setHeader("Retry-After", "20"),
        )
        // When
        val result = dataSource.getFlightDetail(number, OUTBOUND)
        // Then
        assertEquals(Result.Error(AppError.RateLimited(retryAfterSeconds = 20)), result)
    }

    private fun enqueueDetail() {
        mockWebServerRule.server.enqueue(
            MockResponse()
                .setResponseCode(200)
                .setHeader("Content-Type", "application/json")
                .setBody("flight_detail.json".readJsonAsset()),
        )
    }

    private fun expectedDetail() = flightDetail {
        withDeparture(
            flightDetailLeg {
                withAirportName("Agoncillo")
                withScheduled("11:00")
            },
        )
        withArrival(
            flightDetailLeg {
                withIata("AGP")
                withAirportName("Costa del Sol")
                withCity("Málaga")
                withScheduled("12:15")
                withTerminal("1")
                withGate(null)
                withCheckInDesk(null)
                withLatitude(36.6749)
                withLongitude(-4.4991)
            },
        )
    }
}
