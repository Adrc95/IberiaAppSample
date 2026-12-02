package com.adrc95.iberia.domain.repository

import com.adrc95.iberia.domain.model.LastSearch
import kotlinx.coroutines.flow.Flow

interface LastSearchRepository {
    fun lastSearch(): Flow<LastSearch>

    suspend fun save(search: LastSearch)
}
