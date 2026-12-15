package com.officework.ecom.data.mapper

import com.officework.ecom.data.dto.*
import com.officework.ecom.domain.model.*
import javax.inject.Inject
import okhttp3.HttpUrl

class CatalogueMapper @Inject constructor(private val baseUrl: HttpUrl) {
    fun toDomain(item: ProductDto) = with(item) {
        Product(id, title, description, price, category, rating.rate, rating.count,
            requireNotNull(baseUrl.resolve(imageUrl)).toString())
    }

    fun toDomain(home: HomeDto) = Catalogue(
        listOf(Shelf("Editor’s picks", home.featured.map(::toDomain))),
        home.categories.map { Category(it.id, it.name) },
    )

    fun toDomain(group: GroupDto) = Catalogue(
        listOf(
            Shelf("Top rated", group.topRated.map(::toDomain)),
            Shelf("More to explore", group.additional.map(::toDomain)),
        ).filter { it.products.isNotEmpty() }
    )

    fun toDomain(results: ResultsDto, term: String) =
        Catalogue(listOf(Shelf("Results for “$term”", results.products.map(::toDomain))))
}
