package com.adrc95.iberia.data.datasource

import com.adrc95.iberia.domain.builder.lastSearch
import com.adrc95.iberia.domain.model.LastSearch
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class FakeLastSearchDataSource(initial: LastSearch = lastSearch()) : LastSearchDataSource {
    private val state = MutableStateFlow(initial)

    override fun lastSearch(): Flow<LastSearch> = state

    override suspend fun save(search: LastSearch) {
        state.value = search
    }
}
