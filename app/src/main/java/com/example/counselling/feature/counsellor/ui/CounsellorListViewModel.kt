// Module 3 | Owner: Jeremy
package com.example.counselling.feature.counsellor.ui

import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.counselling.core.domain.Counsellor
import com.example.counselling.core.ui.BaseViewModel
import com.example.counselling.feature.counsellor.domain.CounsellorRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CounsellorListUiState(
    val isLoading: Boolean = true,
    val isRefreshing: Boolean = false,
    val error: String? = null,
    val counsellors: List<Counsellor> = emptyList(),
    val query: String = "",
    val specialisation: String = "All",
    val availableThisWeekOnly: Boolean = false,
    // Counsellor/User equality is id-only, so edited details need a version bump.
    val contentVersion: Long = 0,
)

// OOP: Inheritance - this ViewModel extends BaseViewModel and reuses its shared UiMessage channel.

class CounsellorListViewModel(
    private val repository: CounsellorRepository,
) : BaseViewModel() {

    private val _uiState = MutableStateFlow(CounsellorListUiState())
    val uiState: StateFlow<CounsellorListUiState> = _uiState.asStateFlow()

    init {
        load()
    }

    fun onQueryChange(value: String) = _uiState.update { it.copy(query = value) }

    fun onSpecialisationChange(value: String) =
        _uiState.update { it.copy(specialisation = value) }

    fun onAvailableThisWeekChange(value: Boolean) =
        _uiState.update { it.copy(availableThisWeekOnly = value) }

    fun refresh() = load(refresh = true)
    fun retry() = load()

    private fun load(refresh: Boolean = false) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = !refresh && it.counsellors.isEmpty(),
                    isRefreshing = refresh,
                    error = null,
                )
            }
            repository.getCounsellors()
                .onSuccess { counsellors ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isRefreshing = false,
                            counsellors = counsellors,
                            error = null,
                            contentVersion = it.contentVersion + 1,
                        )
                    }
                }
                .onFailure { error ->
                    _uiState.update { state ->
                        state.copy(
                            isLoading = false,
                            isRefreshing = false,
                            error = error.message ?: "Could not load counsellors.",
                        )
                    }
                }
        }
    }

    companion object {
        fun factory(repository: CounsellorRepository) = viewModelFactory {
            initializer { CounsellorListViewModel(repository) }
        }
    }
}
