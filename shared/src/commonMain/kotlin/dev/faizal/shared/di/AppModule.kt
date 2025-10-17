package dev.faizal.shared.di

import org.koin.dsl.module
import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.network.http.DefaultHttpEngine
import dev.faizal.shared.data.ApolloCountryClient
import dev.faizal.shared.domain.CountryClient
import dev.faizal.shared.viewmodel.CountryViewModel

val appModule = module {

    single {
        ApolloClient.Builder()
            .serverUrl("https://countries.trevorblades.com/graphql")
            .httpEngine(DefaultHttpEngine(timeoutMillis = 60_000))
            .build()
    }

    single<CountryClient> {
        ApolloCountryClient(get())
    }

    factory {
        CountryViewModel(get())
    }
}
