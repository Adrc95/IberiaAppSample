package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.model.LastSearch
import com.adrc95.iberia.domain.repository.LastSearchRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class GetLastSearchUseCase @Inject constructor(private val repository: LastSearchRepository) {
    operator fun invoke(): Flow<LastSearch> = repository.lastSearch()
}
