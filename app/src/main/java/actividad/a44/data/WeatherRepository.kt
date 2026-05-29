package actividad.a44E21270156.data

import java.io.IOException
import kotlin.math.roundToInt

class WeatherRepository(
    private val geocodingApi: GeocodingApi = OpenMeteoApi.geocoding,
    private val forecastApi: ForecastApi = OpenMeteoApi.forecast
) {
    suspend fun loadWeather(city: String): Result<WeatherReport> = runCatching {
        val cleanCity = city.trim()
        require(cleanCity.length >= 2) { "Escribe al menos dos letras de una ciudad." }

        val location = geocodingApi.searchCity(cleanCity).results.firstOrNull()
            ?: throw IllegalArgumentException("No se encontro una ciudad con ese nombre.")

        val forecast = forecastApi.getForecast(
            latitude = location.latitude,
            longitude = location.longitude
        )

        forecast.toWeatherReport(location)
    }.recoverCatching { error ->
        when (error) {
            is IOException -> throw IOException("No se pudo conectar con la API. Revisa tu conexion.", error)
            else -> throw error
        }
    }

    private fun ForecastResponse.toWeatherReport(location: LocationDto): WeatherReport {
        val currentWeather = current ?: error("La API no devolvio condiciones actuales.")
        val dailyForecast = daily ?: error("La API no devolvio el pronostico diario.")

        val days = dailyForecast.time.mapIndexed { index, date ->
            DailyForecast(
                date = date,
                description = weatherCodeDescription(dailyForecast.weatherCode.getOrNull(index)),
                maxTemperature = dailyForecast.maxTemperature.getOrNull(index),
                minTemperature = dailyForecast.minTemperature.getOrNull(index)
            )
        }

        return WeatherReport(
            cityName = location.name,
            region = listOfNotNull(location.admin1, location.country).joinToString(", "),
            timezone = timezone ?: location.timezone.orEmpty(),
            updatedAt = currentWeather.time.orEmpty(),
            current = CurrentWeather(
                temperature = currentWeather.temperature,
                humidity = currentWeather.humidity?.roundToInt(),
                windSpeed = currentWeather.windSpeed,
                description = weatherCodeDescription(currentWeather.weatherCode),
                temperatureUnit = currentUnits?.temperature ?: "\u00B0C",
                humidityUnit = currentUnits?.humidity ?: "%",
                windUnit = currentUnits?.windSpeed ?: "km/h"
            ),
            forecast = days
        )
    }
}

data class WeatherReport(
    val cityName: String,
    val region: String,
    val timezone: String,
    val updatedAt: String,
    val current: CurrentWeather,
    val forecast: List<DailyForecast>
)

data class CurrentWeather(
    val temperature: Double?,
    val humidity: Int?,
    val windSpeed: Double?,
    val description: String,
    val temperatureUnit: String,
    val humidityUnit: String,
    val windUnit: String
)

data class DailyForecast(
    val date: String,
    val description: String,
    val maxTemperature: Double?,
    val minTemperature: Double?
)

fun weatherCodeDescription(code: Int?): String = when (code) {
    0 -> "Cielo despejado"
    1, 2, 3 -> "Parcialmente nublado"
    45, 48 -> "Niebla"
    51, 53, 55 -> "Llovizna"
    56, 57 -> "Llovizna helada"
    61, 63, 65 -> "Lluvia"
    66, 67 -> "Lluvia helada"
    71, 73, 75, 77 -> "Nieve"
    80, 81, 82 -> "Chubascos"
    85, 86 -> "Nevadas"
    95, 96, 99 -> "Tormenta"
    else -> "Condicion no clasificada"
}
