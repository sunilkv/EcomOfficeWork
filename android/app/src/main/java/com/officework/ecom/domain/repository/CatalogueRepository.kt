package com.officework.ecom.domain.repository

import com.officework.ecom.domain.model.*

interface CatalogueRepository {
    suspend fun home(): Catalogue

    suspend fun category(id: String): Catalogue

    suspend fun search(term: String): Catalogue

    suspend fun product(id: Int): Product
}
