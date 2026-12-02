package com.adrc95.iberia.data.repository

import app.cash.turbine.test
import com.adrc95.iberia.data.datasource.FakeLastSearchDataSource
import com.adrc95.iberia.domain.builder.lastSearch
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class LastSearchRepositoryTest {
    @Test
    fun `when observing then emits the saved search`() = runTest {
        // Given
        val search = lastSearch()
        val repository = LastSearchRepositoryImpl(FakeLastSearchDataSource(initial = search))
        // When
        repository.lastSearch().test {
            // Then
            assertEquals(search, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `when saving then the next read returns that search`() = runTest {
        // Given
        val repository = LastSearchRepositoryImpl(FakeLastSearchDataSource())
        val updated = lastSearch { withOutboundDate(null) }
        // When
        repository.save(updated)
        // Then
        repository.lastSearch().test {
            assertEquals(updated, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
