package com.adrc95.iberia.framework.database.dao

import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.adrc95.iberia.framework.database.IberiaDatabase
import com.adrc95.iberia.framework.database.builder.recentFlightEntity
import java.time.LocalDate
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RecentFlightDaoTest {
    private lateinit var database: IberiaDatabase
    private lateinit var dao: RecentFlightDao

    @Before
    fun setUp() {
        database =
            Room
                .inMemoryDatabaseBuilder(
                    ApplicationProvider.getApplicationContext(),
                    IberiaDatabase::class.java,
                ).setDriver(AndroidSQLiteDriver())
                .build()
        dao = database.recentFlightDao()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun givenSixFlights_whenTrim_thenKeepsTheFiveNewest() = runTest {
        // Given
        val date = LocalDate.of(2026, 12, 3)
        (1..6).forEach { index ->
            dao.upsert(
                recentFlightEntity {
                    withNumber("IB $index")
                    withFlightDate(date.toString())
                    withQueriedAt(index.toLong())
                },
            )
        }
        // When
        dao.trim(5)
        // Then
        val recent = dao.observeRecent(10).first()
        assertEquals(5, recent.size)
        assertTrue(recent.none { it.number == "IB 1" })
    }

    @Test
    fun givenFlights_whenObserve_thenReturnsNewestFirst() = runTest {
        // Given
        val date = LocalDate.of(2026, 12, 3)
        dao.upsert(
            recentFlightEntity {
                withNumber("IB 1")
                withFlightDate(date.toString())
                withQueriedAt(1)
            },
        )
        dao.upsert(
            recentFlightEntity {
                withNumber("IB 2")
                withFlightDate(date.toString())
                withQueriedAt(2)
            },
        )
        // When
        val recent = dao.observeRecent(10).first()
        // Then
        assertEquals(listOf("IB 2", "IB 1"), recent.map { it.number })
    }

    @Test
    fun givenSameFlightAndDate_whenUpsert_thenUpdatesIt() = runTest {
        // Given
        val date = LocalDate.of(2026, 12, 3)
        dao.upsert(
            recentFlightEntity {
                withNumber("IB 1")
                withFlightDate(date.toString())
                withQueriedAt(1)
            },
        )
        // When
        dao.upsert(
            recentFlightEntity {
                withNumber("IB 1")
                withFlightDate(date.toString())
                withQueriedAt(2)
                withAirline("Iberia Express")
            },
        )
        // Then
        val recent = dao.observeRecent(10).first()
        assertEquals(1, recent.size)
        assertEquals("Iberia Express", recent.first().airline)
    }

    @Test
    fun givenTwoDates_whenDelete_thenRemovesOnlyThatDate() = runTest {
        // Given
        val date = LocalDate.of(2026, 12, 3)
        dao.upsert(
            recentFlightEntity {
                withNumber("IB 1")
                withFlightDate(date.toString())
                withQueriedAt(1)
            },
        )
        dao.upsert(
            recentFlightEntity {
                withNumber("IB 1")
                withFlightDate(date.plusDays(1).toString())
                withQueriedAt(2)
            },
        )
        // When
        dao.delete(number = "IB 1", flightDate = date.toString())
        // Then
        val recent = dao.observeRecent(10).first()
        assertEquals(1, recent.size)
        assertEquals(date.plusDays(1).toString(), recent.first().flightDate)
    }
}
