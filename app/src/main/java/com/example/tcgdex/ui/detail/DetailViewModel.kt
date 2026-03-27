package com.example.tcgdex.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tcgdex.data.remote.NetworkResult
import com.example.tcgdex.data.repository.CardRepository
import com.example.tcgdex.model.CardDetail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface DetailUiState {
    data object Loading : DetailUiState
    data class Success(val card: CardDetail) : DetailUiState
    data class Error(val message: String) : DetailUiState
}

class DetailViewModel(
    private val cardId: String,
    private val cardRepository: CardRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        loadCard()
    }

    fun loadCard() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            _uiState.value = when (val result = cardRepository.getCardDetail(cardId)) {
                is NetworkResult.Success -> DetailUiState.Success(result.data)
                is NetworkResult.Error -> DetailUiState.Error("Server error (${result.code})")
                is NetworkResult.Exception -> DetailUiState.Error("No internet connection")
            }
        }
    }
}
