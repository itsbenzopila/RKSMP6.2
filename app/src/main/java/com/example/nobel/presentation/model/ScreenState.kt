package com.example.nobel.presentation.model

import com.example.nobel.domain.model.NobelPrize

sealed interface ScreenState {
    object Loading : ScreenState
    data class Success(val data: List<NobelPrize>) : ScreenState
    data class Error(val message: String) : ScreenState
}