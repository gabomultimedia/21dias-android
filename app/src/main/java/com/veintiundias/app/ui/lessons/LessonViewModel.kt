package com.veintiundias.app.ui.lessons

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.veintiundias.app.data.api.ApiResult
import com.veintiundias.app.data.repository.LessonRepository
import com.veintiundias.app.domain.models.Lesson
import com.veintiundias.app.domain.models.ProgressResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LessonState(
    val isLoading: Boolean = false,
    val lesson: Lesson? = null,
    val isCompleted: Boolean = false,
    val progressResponse: ProgressResponse? = null,
    val error: String? = null
)

@HiltViewModel
class LessonViewModel @Inject constructor(
    private val lessonRepository: LessonRepository
) : ViewModel() {

    private val _state = MutableStateFlow(LessonState())
    val state: StateFlow<LessonState> = _state.asStateFlow()

    fun loadLesson(day: Int) {
        viewModelScope.launch {
            _state.value = LessonState(isLoading = true)
            when (val result = lessonRepository.getLesson(day)) {
                is ApiResult.Success -> {
                    _state.value = LessonState(lesson = result.data)
                }
                is ApiResult.Error -> {
                    _state.value = LessonState(error = result.message)
                }
                is ApiResult.Loading -> {}
            }
        }
    }

    fun completeLesson(day: Int) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            when (val result = lessonRepository.completeLesson(day)) {
                is ApiResult.Success -> {
                    _state.value = _state.value.copy(
                        isCompleted = true,
                        progressResponse = result.data,
                        isLoading = false
                    )
                }
                is ApiResult.Error -> {
                    _state.value = _state.value.copy(error = result.message, isLoading = false)
                }
                is ApiResult.Loading -> {}
            }
        }
    }
}