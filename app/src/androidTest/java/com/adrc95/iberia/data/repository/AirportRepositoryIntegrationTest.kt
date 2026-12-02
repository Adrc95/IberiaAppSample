package com.adrc95.iberia.data.repository

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.adrc95.iberia.domain.repository.AirportRepository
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
class AirportRepositoryIntegrationTest {
    @get:Rule(order = 0)
    val mockWebServerRule = MockWebServerRule()

    @get:Rule(order = 1)
    val hiltRule = HiltAndroidRule(this)

    @Inject
    lateinit var repository: AirportRepository

    @Before
    fun setUp() {
        hiltRule.inject()
    }

    @Test
    fun givenSameSearch_whenSearchTwice_thenOnlyOneRequestIsSent() = runTest {
        // Given
        enqueueAirports()
        // When
        repository.search("mad")
        repository.search("mad")
        // Then
        assertEquals(1, mockWebServerRule.server.requestCount)
    }

    @Test
    fun givenTermWithSpacesAndUppercase_whenSearch_thenUsesTheCachedResult() = runTest {
        // Given
        enqueueAirports()
        // When
        repository.search("  MAD ")
        repository.search("mad")
        // Then
        assertEquals(1, mockWebServerRule.server.requestCount)
    }

    @Test
    fun givenNearbyCoordinates_whenSearchTwice_thenOnlyOneRequestIsSent() = runTest {
        // Given
        enqueueAirports()
        // When
        repository.searchByLocation(42.4606, -2.3201)
        repository.searchByLocation(42.4611, -2.3199)
        // Then
        assertEquals(1, mockWebServerRule.server.requestCount)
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
