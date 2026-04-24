package com.example.greetingcard.ui.preview

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.greetingcard.R
import com.example.greetingcard.data.remote.QuoteApi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

sealed class PreviewQuoteUiState {
    data object Loading : PreviewQuoteUiState()

    data class Success(val text: String) : PreviewQuoteUiState()

    data class Error(val message: String) : PreviewQuoteUiState()
}

@HiltViewModel
class CardPreviewViewModel @Inject constructor(
    application: Application,
    private val quoteApi: QuoteApi,
) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow<PreviewQuoteUiState>(PreviewQuoteUiState.Loading)
    val uiState: StateFlow<PreviewQuoteUiState> = _uiState.asStateFlow()

    init {
        loadQuote()
    }

    private fun loadQuote() {
        viewModelScope.launch {
            _uiState.value = PreviewQuoteUiState.Loading
            try {
                val response = quoteApi.randomQuote()
                val line = getApplication<Application>().getString(
                    R.string.preview_quote_format,
                    response.quote,
                    response.author,
                )
                _uiState.value = PreviewQuoteUiState.Success(line)
            } catch (_: IOException) {
                _uiState.value = PreviewQuoteUiState.Error(
                    getApplication<Application>().getString(R.string.quote_load_error_network),
                )
            } catch (e: HttpException) {
                _uiState.value = PreviewQuoteUiState.Error(
                    getApplication<Application>().getString(
                        R.string.quote_load_error_http,
                        e.code(),
                    ),
                )
            } catch (_: Exception) {
                _uiState.value = PreviewQuoteUiState.Error(
                    getApplication<Application>().getString(R.string.quote_load_error_unknown),
                )
            }
        }
    }
}
