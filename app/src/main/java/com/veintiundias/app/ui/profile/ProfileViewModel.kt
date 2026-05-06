package com.veintiundias.app.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.veintiundias.app.data.api.ApiResult
import com.veintiundias.app.data.repository.AuthRepository
import com.veintiundias.app.data.repository.ProgressRepository
import com.veintiundias.app.domain.models.Badge
import com.veintiundias.app.domain.models.Progress
import com.veintiundias.app.domain.models.Streak
import com.veintiundias.app.domain.models.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProfileState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val progress: Progress? = null,
    val streak: Streak? = null,
    val badges: List<Badge> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val progressRepository: ProgressRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ProfileState())
    val state: StateFlow<ProfileState> = _state.asStateFlow()

    init {
        loadProfile()
    }

    private fun loadProfile() {
        viewModelScope.launch {
            authRepository.user.collectLatest { user ->
                _state.value = _state.value.copy(user = user)
            }
        }
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            when (val result = progressRepository.getProgress()) {
                is ApiResult.Success -> {
                    _state.value = _state.value.copy(progress = result.data)
                }
                is ApiResult.Error -> {}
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

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
        }
    }
}