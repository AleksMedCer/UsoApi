package actividad.a44E21270156

import actividad.a44E21270156.data.CurrentWeather
import actividad.a44E21270156.data.DailyForecast
import actividad.a44E21270156.data.WeatherReport
import actividad.a44E21270156.ui.theme.A44Theme
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            A44Theme(dynamicColor = false) {
                WeatherApp()
            }
        }
    }
}

@Composable
fun WeatherApp(viewModel: WeatherViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        WeatherScreen(
            state = state,
            onQueryChange = viewModel::updateQuery,
            onSearch = viewModel::search,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun WeatherScreen(
    state: WeatherUiState,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF3F7F2))
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        AppHeader()
        SearchSection(
            query = state.query,
            isLoading = state.isLoading,
            onQueryChange = onQueryChange,
            onSearch = onSearch
        )

        when {
            state.isLoading && state.report == null -> LoadingCard()
            state.errorMessage != null -> ErrorCard(message = state.errorMessage, onRetry = onSearch)
            state.report != null -> WeatherContent(report = state.report, onRefresh = onSearch)
        }
    }
}

@Composable
private fun AppHeader() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(54.dp)
                .clip(CircleShape)
                .background(
                    Brush.linearGradient(
                        colors = listOf(Color(0xFFFFC857), Color(0xFF0E7490))
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "CA",
                color = Color.White,
                fontWeight = FontWeight.Black,
                fontSize = 18.sp
            )
        }
        Column {
            Text(
                text = "Clima Abierto",
                style = MaterialTheme.typography.headlineSmall,
                color = Color(0xFF102A43),
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Datos meteorologicos en tiempo real",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF52616B)
            )
        }
    }
}

@Composable
private fun SearchSection(
    query: String,
    isLoading: Boolean,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Ciudad") },
                singleLine = true,
                enabled = !isLoading,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { onSearch() }),
                trailingIcon = {
                    IconButton(onClick = onSearch, enabled = !isLoading) {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = "Buscar ciudad"
                        )
                    }
                }
            )

            Button(
                onClick = onSearch,
                enabled = !isLoading,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0E7490)),
                contentPadding = PaddingValues(vertical = 12.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Search,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text("Consultar clima")
            }
        }
    }
}

@Composable
private fun LoadingCard() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.White,
        shape = RoundedCornerShape(8.dp),
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CircularProgressIndicator(color = Color(0xFF0E7490))
            Text(
                text = "Consultando API...",
                color = Color(0xFF52616B),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun ErrorCard(message: String, onRetry: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF7ED)),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "No se pudo mostrar el clima",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF9A3412)
            )
            Text(text = message, color = Color(0xFF7C2D12))
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEA580C))
            ) {
                Icon(
                    imageVector = Icons.Rounded.Refresh,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text("Reintentar")
            }
        }
    }
}

@Composable
private fun WeatherContent(report: WeatherReport, onRefresh: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        CurrentWeatherCard(report = report, onRefresh = onRefresh)
        ForecastSection(forecast = report.forecast)
    }
}

@Composable
private fun CurrentWeatherCard(report: WeatherReport, onRefresh: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF102A43)),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = report.cityName,
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    if (report.region.isNotBlank()) {
                        Text(text = report.region, color = Color(0xFFBCCCDC))
                    }
                    if (report.updatedAt.isNotBlank()) {
                        Text(
                            text = "Actualizado: ${report.updatedAt}",
                            color = Color(0xFF9FB3C8),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
                IconButton(onClick = onRefresh) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = "Actualizar clima",
                        tint = Color.White
                    )
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = report.current.temperature.formatTemperature(report.current.temperatureUnit),
                    color = Color.White,
                    fontSize = 50.sp,
                    fontWeight = FontWeight.Black
                )
                Text(
                    text = report.current.description,
                    color = Color(0xFFFFD166),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }

            CurrentMetricRow(current = report.current, timezone = report.timezone)
        }
    }
}

@Composable
private fun CurrentMetricRow(current: CurrentWeather, timezone: String) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            MetricChip(
                label = "Humedad",
                value = current.humidity?.let { "$it ${current.humidityUnit}" } ?: "--",
                modifier = Modifier.weight(1f)
            )
            MetricChip(
                label = "Viento",
                value = current.windSpeed?.let { "${it.formatOneDecimal()} ${current.windUnit}" } ?: "--",
                modifier = Modifier.weight(1f)
            )
        }
        MetricChip(
            label = "Zona horaria",
            value = timezone.ifBlank { "Auto" },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun MetricChip(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = Color(0xFF243B53),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
            Text(
                text = label,
                color = Color(0xFF9FB3C8),
                style = MaterialTheme.typography.labelMedium
            )
            Text(
                text = value,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ForecastSection(forecast: List<DailyForecast>) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = "Pronostico de 7 dias",
            style = MaterialTheme.typography.titleLarge,
            color = Color(0xFF102A43),
            fontWeight = FontWeight.Bold
        )
        forecast.forEach { day ->
            ForecastDayRow(day = day)
        }
    }
}

@Composable
private fun ForecastDayRow(day: DailyForecast) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.White,
        shape = RoundedCornerShape(8.dp),
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = day.date,
                    color = Color(0xFF102A43),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = day.description,
                    color = Color(0xFF52616B),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Text(
                text = "${day.minTemperature.formatCompact()} / ${day.maxTemperature.formatCompact()}",
                color = Color(0xFF0E7490),
                fontWeight = FontWeight.Black
            )
        }
    }
}

private fun Double?.formatTemperature(unit: String): String =
    this?.let { "${it.formatOneDecimal()}$unit" } ?: "--"

private fun Double?.formatCompact(): String =
    this?.let { "${it.roundToIntString()}\u00B0C" } ?: "--"

private fun Double.formatOneDecimal(): String =
    String.format(Locale.US, "%.1f", this)

private fun Double.roundToIntString(): String =
    String.format(Locale.US, "%.0f", this)

@Preview(showBackground = true)
@Composable
fun WeatherScreenPreview() {
    A44Theme(dynamicColor = false) {
        WeatherScreen(
            state = WeatherUiState(
                report = WeatherReport(
                    cityName = "Monterrey",
                    region = "Nuevo Leon, Mexico",
                    timezone = "America/Monterrey",
                    updatedAt = "2026-05-05T10:00",
                    current = CurrentWeather(
                        temperature = 28.4,
                        humidity = 42,
                        windSpeed = 12.7,
                        description = "Parcialmente nublado",
                        temperatureUnit = "\u00B0C",
                        humidityUnit = "%",
                        windUnit = "km/h"
                    ),
                    forecast = listOf(
                        DailyForecast("2026-05-05", "Parcialmente nublado", 31.0, 20.0),
                        DailyForecast("2026-05-06", "Lluvia", 27.0, 19.0)
                    )
                )
            ),
            onQueryChange = {},
            onSearch = {}
        )
    }
}
