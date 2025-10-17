package dev.faizal.shared.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.faizal.shared.domain.CountryClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CountryViewModel(
    private val countryClient: CountryClient
) : ViewModel () {

    private val _state = MutableStateFlow(CountriesState())
    val state: StateFlow<CountriesState> = _state

    init{
       getCountries()
    }

    fun getCountries() {
        viewModelScope.launch {
            println("Fetching countries...")
            _state.value = _state.value.copy(isLoading = true)
            val countries = countryClient.getCountries()
            println("Fetching countries... $countries")
            _state.value = _state.value.copy(
                countries = countries,
                isLoading = false
            )
        }
    }

    fun getCountryDetail(code: String) {
        viewModelScope.launch {
            val detail = countryClient.getDetailedCountry(code)
            _state.value = _state.value.copy(selectedCountry = detail)
        }
    }

    fun dismissCountryDialog() {
        _state.update { it.copy(
            selectedCountry = null
        ) }
    }
}
