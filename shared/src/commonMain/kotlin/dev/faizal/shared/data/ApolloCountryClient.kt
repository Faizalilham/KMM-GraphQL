package dev.faizal.shared.data

import com.apollographql.apollo.ApolloClient
import dev.faizal.shared.CountriesQuery
import dev.faizal.shared.CountryQuery
import dev.faizal.shared.domain.CountryClient
import dev.faizal.shared.domain.DetailedCountry
import dev.faizal.shared.domain.SimpleCountry

class ApolloCountryClient(
    private val apolloClient : ApolloClient
) : CountryClient {

    override suspend fun getCountries(): List<SimpleCountry> {
        return try {
            println("Starting query...")
            val response = apolloClient
                .query(CountriesQuery())
                .execute()

            println("Query executed")
            println("Has errors: ${response.hasErrors()}")
            println("Errors: ${response.errors}")
            println("Exception: ${response.exception}")
            println("Response data: ${response.data}")

            response.data
                ?.countries
                ?.map { it.toSimpleCountry() }
                ?: emptyList()
        } catch (e: Exception) {
            println("Exception caught: ${e.message}")
            e.printStackTrace()
            emptyList()
        }
    }

    override suspend fun getDetailedCountry(code : String): DetailedCountry? {
        return apolloClient
            .query(CountryQuery(code))
            .execute()
            .data
            ?.country
            ?.toDetailedCountry()
    }
}