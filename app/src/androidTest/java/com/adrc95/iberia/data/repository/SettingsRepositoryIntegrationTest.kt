package com.adrc95.iberia.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.adrc95.iberia.data.DataConstants
import com.adrc95.iberia.domain.builder.INBOUND
import com.adrc95.iberia.domain.builder.lastSearch
import com.adrc95.iberia.domain.model.ThemeMode
import com.adrc95.iberia.domain.repository.LastSearchRepository
import com.adrc95.iberia.domain.repository.ThemeRepository
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import javax.inject.Inject
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class SettingsRepositoryIntegrationTest {
    @get:Rule
    val hiltRule = HiltAndroidRule(this)

    @Inject
    lateinit var themeRepository: ThemeRepository

    @Inject
    lateinit var lastSearchRepository: LastSearchRepository

    @Inject
    lateinit var dataStore: DataStore<Preferences>

    @Before
    fun setUp() {
        hiltRule.inject()
        runBlocking {
            dataStore.edit { it.clear() }
        }
    }

    @Test
    fun givenNoStoredTheme_whenThemeMode_thenReturnsSystem() = runTest {
        // Then
        assertEquals(ThemeMode.SYSTEM, themeRepository.themeMode().first())
    }

    @Test
    fun givenDarkMode_whenSetThemeMode_thenReturnsDark() = runTest {
        // When
        themeRepository.setThemeMode(ThemeMode.DARK)

        // Then
        assertEquals(ThemeMode.DARK, themeRepository.themeMode().first())
    }

    @Test
    fun givenUnknownStoredValue_whenThemeMode_thenReturnsSystem() = runTest {
        // Given
        val themeModeKey = stringPreferencesKey(DataConstants.THEME_MODE_KEY)
        dataStore.edit { preferences -> preferences[themeModeKey] = "unexpected" }
        // Then
        assertEquals(ThemeMode.SYSTEM, themeRepository.themeMode().first())
    }

    @Test
    fun givenSavedSearch_whenLastSearch_thenReturnsIt() = runTest {
        // Given
        val search = lastSearch()
        // When
        lastSearchRepository.save(search)
        // Then
        assertEquals(search, lastSearchRepository.lastSearch().first())
    }

    @Test
    fun givenNewDates_whenSave_thenKeepsTheLatestSearch() = runTest {
        // Given
        lastSearchRepository.save(lastSearch())
        // When
        lastSearchRepository.save(
            lastSearch {
                withOutboundDate(INBOUND)
                withIsRoundTrip(false)
            },
        )
        // Then
        val stored = lastSearchRepository.lastSearch().first()
        assertEquals(INBOUND, stored.outboundDate)
        assertFalse(stored.isRoundTrip)
    }
}
