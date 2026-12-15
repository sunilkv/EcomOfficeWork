package com.officework.ecom.data.repository

import com.officework.ecom.data.api.AisleApi
import com.officework.ecom.data.mapper.CatalogueMapper
import com.officework.ecom.domain.repository.CatalogueRepository
import javax.inject.Inject

class CatalogueRepositoryImpl @Inject constructor(
    private val api: AisleApi,
    private val mapper: CatalogueMapper,
) : CatalogueRepository {
    override suspend fun home() = mapper.toDomain(api.home())

    override suspend fun category(id: String) = mapper.toDomain(api.group(id))

    override suspend fun search(term: String) = mapper.toDomain(api.search(term), term)

    override suspend fun product(id: Int) = mapper.toDomain(api.product(id))
}
