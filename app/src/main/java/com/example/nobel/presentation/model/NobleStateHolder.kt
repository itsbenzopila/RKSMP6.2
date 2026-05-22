package com.example.nobel.presentation.model

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import com.example.nobel.data.repository.NobelRepositoryImpl
import com.example.nobel.domain.usecase.GetNobelPrizesUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class NobelStateHolder(
    private val getNobelPrizesUseCase: GetNobelPrizesUseCase,
    private val scope: CoroutineScope
) {
    private val _state: MutableState<ScreenState> = mutableStateOf(ScreenState.Loading)
    val state: State<ScreenState> = _state

    val yearFilter = mutableStateOf("")
    val categoryFilter = mutableStateOf("All")

    init {
        loadPrizes()
    }

    fun loadPrizes() {
        scope.launch {
            _state.value = ScreenState.Loading
            getNobelPrizesUseCase(yearFilter.value, categoryFilter.value)
                .onSuccess { list -> _state.value = ScreenState.Success(list) }
                .onFailure { err -> _state.value = ScreenState.Error(err.localizedMessage ?: "Unknown Error") }
        }
    }
}

@Composable
fun rememberNobelStateHolder(
    scope: CoroutineScope = rememberCoroutineScope()
): NobelStateHolder {
    val repository = remember { NobelRepositoryImpl() }
    val useCase = remember { GetNobelPrizesUseCase(repository) }
    return remember(scope) { NobelStateHolder(useCase, scope) }
}