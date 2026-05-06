package com.veintiundias.app.ui.diary

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.veintiundias.app.data.api.ApiResult
import com.veintiundias.app.data.repository.DiaryRepository
import com.veintiundias.app.domain.models.DiaryEntry
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DiaryState(
    val isLoading: Boolean = false,
    val entries: List<DiaryEntry> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class DiaryViewModel @Inject constructor(
    private val diaryRepository: DiaryRepository
) : ViewModel() {

    private val _state = MutableStateFlow(DiaryState())
    val state: StateFlow<DiaryState> = _state.asStateFlow()

    init {
        loadEntries()
    }

    fun loadEntries() {
        viewModelScope.launch {
            _state.value = DiaryState(isLoading = true)
            when (val result = diaryRepository.getDiaryEntries()) {
                is ApiResult.Success -> {
                    _state.value = DiaryState(entries = result.data)
                }
                is ApiResult.Error -> {
                    _state.value = DiaryState(error = result.message)
                }
                is ApiResult.Loading -> {}
            }
        }
    }

    fun createEntry(content: String, tags: List<String>? = null) {
        viewModelScope.launch {
            when (val result = diaryRepository.createDiaryEntry(content, null, tags)) {
                is ApiResult.Success -> {
                    loadEntries()
                }
                is ApiResult.Error -> {
                    _state.value = _state.value.copy(error = result.message)
                }
                is ApiResult.Loading -> {}
            }
        }
    }
}