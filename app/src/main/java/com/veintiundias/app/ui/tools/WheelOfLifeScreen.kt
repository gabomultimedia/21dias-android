package com.veintiundias.app.ui.tools

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.veintiundias.app.ui.components.PrimaryButton
import com.veintiundias.app.ui.theme.AppPrimary
import com.veintiundias.app.ui.theme.AppAccent
import com.veintiundias.app.ui.theme.AppSecondary
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WheelOfLifeScreen(
    onNavigateBack: () -> Unit,
    viewModel: ToolsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    var health by remember { mutableIntStateOf(5) }
    var relationships by remember { mutableIntStateOf(5) }
    var finances by remember { mutableIntStateOf(5) }
    var career by remember { mutableIntStateOf(5) }
    var personalDev by remember { mutableIntStateOf(5) }
    var spirituality by remember { mutableIntStateOf(5) }

    LaunchedEffect(Unit) {
        viewModel.loadWheelOfLife()
    }

    LaunchedEffect(state.wheelOfLife) {
        state.wheelOfLife?.let {
            health = it.health
            relationships = it.relationships
            finances = it.finances
            career = it.career
            personalDev = it.personalDev
            spirituality = it.spirituality
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Rueda de la Vida") },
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
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Evalúa cada área de tu vida del 1 al 10",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp)
                            .padding(8.dp)
                    ) {
                        val centerX = size.width / 2
                        val centerY = size.height / 2
                        val maxRadius = min(centerX, centerY) - 20f
                        val categories = listOf(health, relationships, finances, career, personalDev, spirituality)
                        val labels = listOf("Salud", "Relaciones", "Finanzas", "Carrera", "Desarrollo", "Espiritualidad")

                        for (i in 0 until 6) {
                            val angle = Math.toRadians((i * 60 - 90).toDouble())
                            val x = centerX + maxRadius * cos(angle).toFloat()
                            val y = centerY + maxRadius * sin(angle).toFloat()
                            drawLine(
                                color = Color.LightGray,
                                start = Offset(centerX, centerY),
                                end = Offset(x, y),
                                strokeWidth = 1f
                            )
                        }

                        for (level in 1..10) {
                            val radius = (maxRadius * level / 10f)
                            val path = Path()
                            for (i in 0 until 6) {
                                val angle = Math.toRadians((i * 60 - 90).toDouble())
                                val x = centerX + radius * cos(angle).toFloat()
                                val y = centerY + radius * sin(angle).toFloat()
                                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                            }
                            path.close()
                            drawPath(path, Color.LightGray.copy(alpha = 0.3f), style = Stroke(width = 1f))
                        }

                        val values = categories.map { it / 10f }
                        val path = Path()
                        for (i in 0 until 6) {
                            val angle = Math.toRadians((i * 60 - 90).toDouble())
                            val radius = maxRadius * values[i]
                            val x = centerX + radius * cos(angle).toFloat()
                            val y = centerY + radius * sin(angle).toFloat()
                            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                        }
                        path.close()
                        drawPath(path, AppPrimary.copy(alpha = 0.5f))
                        drawPath(path, AppPrimary, style = Stroke(width = 3f))
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            WheelSlider("Salud", health, { health = it }, Color(0xFFE74C3C))
            WheelSlider("Relaciones", relationships, { relationships = it }, Color(0xFF3498DB))
            WheelSlider("Finanzas", finances, { finances = it }, Color(0xFF2ECC71))
            WheelSlider("Carrera", career, { career = it }, Color(0xFFF39C12))
            WheelSlider("Desarrollo Personal", personalDev, { personalDev = it }, AppPrimary)
            WheelSlider("Espiritualidad", spirituality, { spirituality = it }, AppAccent)

            Spacer(modifier = Modifier.height(24.dp))

            PrimaryButton(
                text = "Guardar",
                onClick = { viewModel.saveWheelOfLife(health, relationships, finances, career, personalDev, spirituality) },
                isLoading = state.isLoading
            )

            if (state.isSaved) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "¡Guardado exitosamente!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppAccent
                )
            }
        }
    }
}

@Composable
fun WheelSlider(
    label: String,
    value: Int,
    onValueChange: (Int) -> Unit,
    color: Color
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, style = MaterialTheme.typography.bodyMedium)
            Text(text = "$value/10", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = color)
        }
        Slider(
            value = value.toFloat(),
            onValueChange = { onValueChange(it.toInt()) },
            valueRange = 1f..10f,
            steps = 8,
            colors = SliderDefaults.colors(thumbColor = color, activeTrackColor = color)
        )
    }
}