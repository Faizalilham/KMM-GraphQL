package dev.faizal.shared.data

import dev.faizal.shared.CountriesQuery
import dev.faizal.shared.CountryQuery
import dev.faizal.shared.domain.DetailedCountry
import dev.faizal.shared.domain.SimpleCountry

fun CountryQuery.Country.toDetailedCountry() : DetailedCountry {
    return DetailedCountry(
        code = code,
        name = name,
        emoji = emoji,
        capital = capital ?: "No capital",
        currency = currency ?: "No currency",
        languages = languages.map { it.name },
        continent = continent.name,
    )
}

fun CountriesQuery.Country.toSimpleCountry() : SimpleCountry{
    return SimpleCountry(
        code = code,
        name = name,
        emoji = emoji,
        capital = capital ?: "No capital"
    )
}