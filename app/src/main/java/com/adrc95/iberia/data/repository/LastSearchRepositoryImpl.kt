package com.adrc95.iberia.data.repository

import com.adrc95.iberia.data.datasource.LastSearchDataSource
import com.adrc95.iberia.domain.model.LastSearch
import com.adrc95.iberia.domain.repository.LastSearchRepository
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow

@Singleton
class LastSearchRepositoryImpl @Inject constructor(private val dataSource: LastSearchDataSource) : LastSearchRepository {
    override fun lastSearch(): Flow<LastSearch> = dataSource.lastSearch()

    override suspend fun save(search: LastSearch) = dataSource.save(search)
}
