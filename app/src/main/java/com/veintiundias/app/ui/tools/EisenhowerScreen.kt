package com.veintiundias.app.ui.tools

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.veintiundias.app.data.api.ApiResult
import com.veintiundias.app.data.repository.ToolsRepository
import com.veintiundias.app.domain.models.CreateTaskRequest
import com.veintiundias.app.domain.models.EisenhowerTask
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class EisenhowerState(
    val isLoading: Boolean = false,
    val tasks: List<EisenhowerTask> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class EisenhowerViewModel @Inject constructor(
    private val toolsRepository: ToolsRepository
) : ViewModel() {

    private val _state = MutableStateFlow(EisenhowerState())
    val state: StateFlow<EisenhowerState> = _state.asStateFlow()

    init {
        loadTasks()
    }

    fun loadTasks() {
        viewModelScope.launch {
            _state.value = EisenhowerState(isLoading = true)
            when (val result = toolsRepository.getEisenhowerTasks()) {
                is ApiResult.Success -> {
                    _state.value = EisenhowerState(tasks = result.data)
                }
                is ApiResult.Error -> {
                    _state.value = EisenhowerState(error = result.message)
                }
                is ApiResult.Loading -> {}
            }
        }
    }

    fun createTask(title: String, quadrant: Int) {
        viewModelScope.launch {
            when (val result = toolsRepository.createTask(CreateTaskRequest(title, quadrant))) {
                is ApiResult.Success -> {
                    loadTasks()
                }
                is ApiResult.Error -> {
                    _state.value = _state.value.copy(error = result.message)
                }
                is ApiResult.Loading -> {}
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EisenhowerScreen(
    onNavigateBack: () -> Unit,
    viewModel: EisenhowerViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }
    var selectedQuadrant by remember { mutableIntStateOf(1) }
    var newTaskTitle by remember { mutableStateOf("") }

    val quadrants = listOf(
        Pair(1, "🔥 Urgente e Importante", Color(0xFFE74C3C)),
        Pair(2, "📅 No urgente pero Importante", Color(0xFF3498DB)),
        Pair(3, "⚡ Urgente pero No importante", Color(0xFFF39C12)),
        Pair(4, "🗑️ Ni urgente ni importante", Color(0xFF95A5A6))
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Matriz de Eisenhower") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = Color(0xFF6366F1)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar tarea", tint = Color.White)
            }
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
                    .padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                quadrants.take(2).forEach { (q, label, color) ->
                    QuadrantCard(
                        title = label,
                        color = color,
                        tasks = state.tasks.filter { it.quadrant == q },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                quadrants.drop(2).forEach { (q, label, color) ->
                    QuadrantCard(
                        title = label,
                        color = color,
                        tasks = state.tasks.filter { it.quadrant == q },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        if (showAddDialog) {
            AlertDialog(
                onDismissRequest = { showAddDialog = false },
                title = { Text("Nueva tarea") },
                text = {
                    Column {
                        TextField(
                            value = newTaskTitle,
                            onValueChange = { newTaskTitle = it },
                            label = { Text("Descripción de la tarea") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Cuadrante:", style = MaterialTheme.typography.labelMedium)
                        quadrants.forEach { (q, label, color) ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { selectedQuadrant = q }
                                    .padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = selectedQuadrant == q,
                                    onClick = { selectedQuadrant = q }
                                )
                                Text(text = label, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            if (newTaskTitle.isNotBlank()) {
                                viewModel.createTask(newTaskTitle, selectedQuadrant)
                                newTaskTitle = ""
                                showAddDialog = false
                            }
                        }
                    ) {
                        Text("Agregar")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showAddDialog = false }) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

@Composable
fun QuadrantCard(
    title: String,
    color: Color,
    tasks: List<EisenhowerTask>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .height(200.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f))
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Spacer(modifier = Modifier.height(4.dp))
            LazyColumn {
                items(tasks) { task ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (task.completed) {
                            Icon(
                                Icons.Default.Check,
                                contentDescription = null,
                                tint = color,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Text(
                            text = task.title,
                            style = MaterialTheme.typography.bodySmall,
                            textDecoration = if (task.completed) TextDecoration.LineThrough else null,
                            modifier = Modifier.weight(1f).padding(start = 4.dp)
                        )
                    }
                }
            }
        }
    }
}