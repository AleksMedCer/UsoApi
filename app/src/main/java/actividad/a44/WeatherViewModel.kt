package actividad.a44E21270156

import actividad.a44E21270156.data.WeatherReport
import actividad.a44E21270156.data.WeatherRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val repository: WeatherRepository = WeatherRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    init {
        search()
    }

    fun updateQuery(value: String) {
        _uiState.update { it.copy(query = value) }
    }

    fun search() {
        val city = _uiState.value.query
        _uiState.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            val result = repository.loadWeather(city)
            _uiState.update { current ->
                result.fold(
                    onSuccess = { report ->
                        current.copy(isLoading = false, report = report, errorMessage = null)
                    },
                    onFailure = { error ->
                        current.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Ocurrio un error inesperado."
                        )
                    }
                )
            }
        }
    }
}

data class WeatherUiState(
    val query: String = "Monterrey",
    val isLoading: Boolean = false,
    val report: WeatherReport? = null,
    val errorMessage: String? = null
)
