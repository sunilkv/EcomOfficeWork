package com.officework.ecom.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import com.officework.ecom.data.repository.*
import com.officework.ecom.domain.repository.*

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds abstract fun catalogue(impl: CatalogueRepositoryImpl): CatalogueRepository
    @Binds abstract fun enquiry(impl: EnquiryRepositoryImpl): EnquiryRepository
}
