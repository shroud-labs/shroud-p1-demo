package com.shroudlabs.pdemo.home

sealed interface HomeUiState {
    data object Loading : HomeUiState

    data class Loaded(val title: String) : HomeUiState
}
