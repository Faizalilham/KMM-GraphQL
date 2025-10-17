package dev.faizal.shared.viewmodel

import dev.faizal.shared.domain.DetailedCountry
import dev.faizal.shared.domain.SimpleCountry

data class CountriesState(
    val countries : List<SimpleCountry> = emptyList(),
    val isLoading : Boolean = false,
    val selectedCountry : DetailedCountry? = null
)
