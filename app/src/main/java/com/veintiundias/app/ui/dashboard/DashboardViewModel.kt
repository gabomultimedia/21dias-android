package com.veintiundias.app.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.veintiundias.app.data.api.ApiResult
import com.veintiundias.app.data.repository.AuthRepository
import com.veintiundias.app.data.repository.LessonRepository
import com.veintiundias.app.data.repository.ProgressRepository
import com.veintiundias.app.domain.models.Lesson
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

data class DashboardState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val currentLesson: Lesson? = null,
    val progress: Progress? = null,
    val streak: Streak? = null,
    val error: String? = null
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val lessonRepository: LessonRepository,
    private val progressRepository: ProgressRepository
) : ViewModel() {

    private val _state = MutableStateFlow(DashboardState())
    val state: StateFlow<DashboardState> = _state.asStateFlow()

    init {
        loadUser()
        loadDashboard()
    }

    private fun loadUser() {
        viewModelScope.launch {
            authRepository.user.collectLatest { user ->
                _state.value = _state.value.copy(user = user)
            }
        }
    }

    fun loadDashboard() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)

            when (val result = lessonRepository.getLesson(1)) {
                is ApiResult.Success -> {
                    _state.value = _state.value.copy(currentLesson = result.data)
                }
                is ApiResult.Error -> {
                    _state.value = _state.value.copy(error = result.message)
                }
                is ApiResult.Loading -> {}
            }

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

            _state.value = _state.value.copy(isLoading = false)
        }
    }

    fun getGreeting(): String {
        val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
        return when {
            hour < 12 -> "Buenos días"
            hour < 18 -> "Buenas tardes"
            else -> "Buenas noches"
        }
    }
}