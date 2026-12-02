package com.adrc95.iberia.data.datasource

import com.adrc95.iberia.domain.model.LastSearch
import kotlinx.coroutines.flow.Flow

interface LastSearchDataSource {
    fun lastSearch(): Flow<LastSearch>
    suspend fun save(search: LastSearch)
}
