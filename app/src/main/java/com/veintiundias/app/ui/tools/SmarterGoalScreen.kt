package com.veintiundias.app.ui.tools

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.veintiundias.app.data.api.ApiResult
import com.veintiundias.app.data.repository.ToolsRepository
import com.veintiundias.app.domain.models.CreateGoalRequest
import com.veintiundias.app.ui.components.PrimaryButton
import com.veintiundias.app.ui.theme.AppPrimary
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SmarterGoalState(
    val isLoading: Boolean = false,
    val isSaved: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class SmarterGoalViewModel @Inject constructor(
    private val toolsRepository: ToolsRepository
) : ViewModel() {

    private val _state = MutableStateFlow(SmarterGoalState())
    val state: StateFlow<SmarterGoalState> = _state.asStateFlow()

    fun createGoal(
        title: String,
        specific: String,
        measurable: String,
        achievable: String,
        relevant: String,
        timeBound: String,
        exciting: String,
        steps: List<String>
    ) {
        viewModelScope.launch {
            _state.value = SmarterGoalState(isLoading = true)
            when (val result = toolsRepository.createGoal(
                CreateGoalRequest(title, specific, measurable, achievable, relevant, timeBound, exciting, steps)
            )) {
                is ApiResult.Success -> {
                    _state.value = SmarterGoalState(isSaved = true)
                }
                is ApiResult.Error -> {
                    _state.value = SmarterGoalState(error = result.message)
                }
                is ApiResult.Loading -> {}
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun SmarterGoalScreen(
    onNavigateBack: () -> Unit,
    viewModel: SmarterGoalViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val pagerState = rememberPagerState(pageCount = { 7 })

    var title by remember { mutableStateOf("") }
    var specific by remember { mutableStateOf("") }
    var measurable by remember { mutableStateOf("") }
    var achievable by remember { mutableStateOf("") }
    var relevant by remember { mutableStateOf("") }
    var timeBound by remember { mutableStateOf("") }
    var exciting by remember { mutableStateOf("") }
    var steps by remember { mutableStateOf("") }

    val stepsList = steps.split("\n").filter { it.isNotBlank() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Meta SMART") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFAFAFA))
                .padding(padding)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                listOf("S", "M", "A", "R", "T", "E").forEachIndexed { index, letter ->
                    val isActive = pagerState.currentPage >= index
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(
                                if (isActive) AppPrimary else Color.LightGray.copy(alpha = 0.3f),
                                shape = RoundedCornerShape(18.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = letter,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isActive) Color.White else Color.Gray,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) { page ->
                Card(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp)
                    ) {
                        val titles = listOf(
                            "🎯 Objetivo",
                            "📊 Medible",
                            "✅ Alcanzable",
                            "🔗 Relevante",
                            "⏰ Tiempo",
                            "✨ Emocionante",
                            "📝 Pasos"
                        )
                        val hints = listOf(
                            "¿Qué quieres lograr exactamente?",
                            "¿Cómo sabrás que lo lograste?",
                            "¿Es posible lograrlo con tus recursos?",
                            "¿Por qué es importante para ti?",
                            "¿Para cuándo quieres lograrlo?",
                            "¿Por qué te apasiona esta meta?",
                            "Enumera los pasos (uno por línea)"
                        )
                        val values = listOf(title, specific, measurable, achievable, relevant, timeBound, exciting, steps)
                        val setters = listOf(
                            { title = it },
                            { specific = it },
                            { measurable = it },
                            { achievable = it },
                            { relevant = it },
                            { timeBound = it },
                            { exciting = it },
                            { steps = it }
                        )

                        Text(
                            text = "Paso ${page + 1}/7",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.Gray
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = titles[page],
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = hints[page],
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        OutlinedTextField(
                            value = values[page],
                            onValueChange = setters[page],
                            modifier = Modifier.fillMaxWidth(),
                            minLines = if (page == 6) 5 else 2,
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (pagerState.currentPage > 0) {
                    OutlinedButton(
                        onClick = { /* Go back handled by pager */ },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Anterior")
                    }
                } else {
                    Spacer(modifier = Modifier.width(1.dp))
                }

                if (pagerState.currentPage < 6) {
                    Button(
                        onClick = { /* Next handled by pager */ },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Siguiente")
                    }
                } else {
                    PrimaryButton(
                        text = "Crear Meta",
                        onClick = {
                            viewModel.createGoal(title, specific, measurable, achievable, relevant, timeBound, exciting, stepsList)
                        },
                        isLoading = state.isLoading,
                        enabled = title.isNotBlank() && timeBound.isNotBlank()
                    )
                }
            }
        }
    }

    if (state.isSaved) {
        AlertDialog(
            onDismissRequest = { onNavigateBack() },
            title = { Text("¡Meta creada!") },
            text = { Text("Tu meta SMART ha sido guardada exitosamente.") },
            confirmButton = {
                TextButton(onClick = onNavigateBack) {
                    Text("Continuar")
                }
            }
        )
    }
}