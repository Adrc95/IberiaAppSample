package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.model.LastSearch
import com.adrc95.iberia.domain.repository.LastSearchRepository
import javax.inject.Inject

class SaveLastSearchUseCase @Inject constructor(private val repository: LastSearchRepository) {
    suspend operator fun invoke(search: LastSearch) = repository.save(search)
}
