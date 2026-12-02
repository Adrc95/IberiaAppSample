package com.adrc95.iberia.framework.network.datasource

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.adrc95.iberia.data.datasource.AirportRemoteDataSource
import com.adrc95.iberia.domain.builder.airport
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
class AirportRemoteDataSourceTest {
    @get:Rule(order = 0)
    val mockWebServerRule = MockWebServerRule()

    @get:Rule(order = 1)
    val hiltRule = HiltAndroidRule(this)

    @Inject
    lateinit var dataSource: AirportRemoteDataSource

    @Before
    fun setUp() {
        hiltRule.inject()
    }

    @Test
    fun givenTerms_whenSearch_thenMapsTheAirports() = runTest {
        // Given
        enqueueAirports()
        // When
        val result = dataSource.searchAirports("mad") as Result.Success
        // Then
        assertEquals(
            listOf(
                airport { withName("Madrid") },
                airport {
                    withIata("AGP")
                    withIcao("LEAG")
                    withName("Agoncillo")
                    withCity("Málaga")
                },
            ),
            result.data,
        )
    }

    @Test
    fun givenShortNameWithDash_whenSearch_thenCleansIt() = runTest {
        // Given
        enqueueAirports()
        // When
        val result = dataSource.searchAirports("mad") as Result.Success
        // Then
        assertEquals("Agoncillo", result.data[1].name)
    }

    @Test
    fun givenCoordinates_whenSearchByLocation_thenSendsThem() = runTest {
        // Given
        enqueueAirports()
        // When
        dataSource.searchAirportsByLocation(42.4606, -2.3201)
        // Then
        val request = mockWebServerRule.server.takeRequest()
        assertTrue(request.path.orEmpty().contains("lat=42.4606"))
        assertTrue(request.path.orEmpty().contains("lon=-2.3201"))
    }

    @Test
    fun givenRateLimit_whenSearch_thenReturnsRetryAfter() = runTest {
        // Given
        mockWebServerRule.server.enqueue(
            MockResponse()
                .setResponseCode(429)
                .setHeader("Retry-After", "15"),
        )
        // When
        val result = dataSource.searchAirports("mad")
        // Then
        assertEquals(Result.Error(AppError.RateLimited(retryAfterSeconds = 15)), result)
    }

    private fun enqueueAirports() {
        mockWebServerRule.server.enqueue(
            MockResponse()
                .setResponseCode(200)
                .setHeader("Content-Type", "application/json")
                .setBody("airports_search.json".readJsonAsset()),
        )
    }
}
