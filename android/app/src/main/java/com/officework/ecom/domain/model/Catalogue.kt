package com.officework.ecom.domain.model

data class Catalogue(val shelves: List<Shelf>, val categories: List<Category> = emptyList())
