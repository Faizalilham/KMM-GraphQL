package dev.kmp.kountry

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import dev.faizal.shared.viewmodel.CountryViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
@Composable
@Preview
fun App() {
    MaterialTheme {
        val windowSizeClass = calculateWindowSizeClass()
        val viewModel: CountryViewModel = koinViewModel()
        val state by viewModel.state.collectAsState()
        CountriesScreen(
            state = state,
            onSelectCountry = viewModel::getCountryDetail,
            onDismissCountryDialog = viewModel::dismissCountryDialog,
            windowSizeClass = windowSizeClass
        )
    }
}