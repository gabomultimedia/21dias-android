package com.veintiundias.app.ui.progress

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.veintiundias.app.data.api.ApiResult
import com.veintiundias.app.data.repository.ProgressRepository
import com.veintiundias.app.domain.models.Badge
import com.veintiundias.app.domain.models.Progress
import com.veintiundias.app.domain.models.Streak
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProgressState(
    val isLoading: Boolean = false,
    val progress: Progress? = null,
    val streak: Streak? = null,
    val badges: List<Badge> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class ProgressViewModel @Inject constructor(
    private val progressRepository: ProgressRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ProgressState())
    val state: StateFlow<ProgressState> = _state.asStateFlow()

    init {
        loadProgress()
    }

    fun loadProgress() {
        viewModelScope.launch {
            _state.value = ProgressState(isLoading = true)

            when (val result = progressRepository.getProgress()) {
                is ApiResult.Success -> {
                    _state.value = _state.value.copy(progress = result.data)
                }
                is ApiResult.Error -> {
                    _state.value = _state.value.copy(error = result.message)
                }
                is ApiResult.Loading -> {}
            }

            when (val result = progressRepository.getStreak()) {
                is ApiResult.Success -> {
                    _state.value = _state.value.copy(streak = result.data)
                }
                is ApiResult.Error -> {}
                is ApiResult.Loading -> {}
            }

            when (val result = progressRepository.getBadges()) {
                is ApiResult.Success -> {
                    _state.value = _state.value.copy(badges = result.data)
                }
                is ApiResult.Error -> {}
                is ApiResult.Loading -> {}
            }

            _state.value = _state.value.copy(isLoading = false)
        }
    }
}