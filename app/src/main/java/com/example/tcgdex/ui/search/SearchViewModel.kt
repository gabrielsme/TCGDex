package com.example.tcgdex.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tcgdex.data.remote.NetworkResult
import com.example.tcgdex.data.repository.CardRepository
import com.example.tcgdex.model.CardBrief
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

sealed interface SearchUiState {
    data object Idle : SearchUiState
    data class Success(
        val cards: List<CardBrief>,
        val isLoading: Boolean = false,
    ) : SearchUiState
    data class Error(val message: String) : SearchUiState
}

@OptIn(FlowPreview::class)
class SearchViewModel(
    private val cardRepository: CardRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<SearchUiState>(SearchUiState.Idle)
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private var searchJob: Job? = null

    init {
        _query
            .debounce(300)
            .map { it.trim() }
            .distinctUntilChanged()
            .filter { it.length >= 3 }
            .onEach { name ->
                searchJob?.cancel()
                searchJob = viewModelScope.launch { searchCards(name) }
            }
            .launchIn(viewModelScope)
    }

    fun onQueryChange(newQuery: String) {
        _query.value = newQuery
        if (newQuery.trim().length < 3) {
            searchJob?.cancel()
            _uiState.value = SearchUiState.Idle
        }
    }

    fun retry() {
        val currentQuery = _query.value.trim()
        if (currentQuery.length >= 3) {
            searchJob?.cancel()
            searchJob = viewModelScope.launch { searchCards(currentQuery) }
        }
    }

    private suspend fun searchCards(name: String) {
        val currentState = _uiState.value
        if (currentState is SearchUiState.Success) {
            _uiState.value = currentState.copy(isLoading = true)
        } else {
            _uiState.value = SearchUiState.Success(cards = emptyList(), isLoading = true)
        }

        _uiState.value = when (val result = cardRepository.searchCards(name)) {
            is NetworkResult.Success -> SearchUiState.Success(cards = result.data)
            is NetworkResult.Error -> SearchUiState.Error("Server error (${result.code})")
            is NetworkResult.Exception -> SearchUiState.Error("No internet connection")
        }
    }
}
