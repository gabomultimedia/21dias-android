package com.veintiundias.app.ui.tools

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.veintiundias.app.data.api.ApiResult
import com.veintiundias.app.data.repository.ToolsRepository
import com.veintiundias.app.domain.models.WheelOfLife
import com.veintiundias.app.domain.models.WheelOfLifeRequest
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ToolsState(
    val isLoading: Boolean = false,
    val wheelOfLife: WheelOfLife? = null,
    val isSaved: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class ToolsViewModel @Inject constructor(
    private val toolsRepository: ToolsRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ToolsState())
    val state: StateFlow<ToolsState> = _state.asStateFlow()

    fun loadWheelOfLife() {
        viewModelScope.launch {
            _state.value = ToolsState(isLoading = true)
            when (val result = toolsRepository.getWheelOfLife()) {
                is ApiResult.Success -> {
                    _state.value = ToolsState(wheelOfLife = result.data)
                }
                is ApiResult.Error -> {
                    _state.value = ToolsState(wheelOfLife = WheelOfLife())
                }
                is ApiResult.Loading -> {}
            }
        }
    }

    fun saveWheelOfLife(health: Int, relationships: Int, finances: Int, career: Int, personalDev: Int, spirituality: Int) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            when (val result = toolsRepository.saveWheelOfLife(WheelOfLifeRequest(health, relationships, finances, career, personalDev, spirituality))) {
                is ApiResult.Success -> {
                    _state.value = _state.value.copy(isSaved = true, isLoading = false)
                }
                is ApiResult.Error -> {
                    _state.value = _state.value.copy(error = result.message, isLoading = false)
                }
                is ApiResult.Loading -> {}
            }
        }
    }
}