package actividad.a44E21270156.data

import com.google.gson.annotations.SerializedName
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface GeocodingApi {
    @GET("v1/search")
    suspend fun searchCity(
        @Query("name") name: String,
        @Query("count") count: Int = 1,
        @Query("language") language: String = "es",
        @Query("format") format: String = "json"
    ): GeocodingResponse
}

interface ForecastApi {
    @GET("v1/forecast")
    suspend fun getForecast(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String = "temperature_2m,relative_humidity_2m,wind_speed_10m,weather_code",
        @Query("daily") daily: String = "weather_code,temperature_2m_max,temperature_2m_min",
        @Query("timezone") timezone: String = "auto",
        @Query("forecast_days") forecastDays: Int = 7
    ): ForecastResponse
}

data class GeocodingResponse(
    val results: List<LocationDto> = emptyList()
)

data class LocationDto(
    val id: Long,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val timezone: String? = null,
    val country: String? = null,
    val admin1: String? = null
)

data class ForecastResponse(
    val timezone: String? = null,
    @SerializedName("current_units") val currentUnits: CurrentUnitsDto? = null,
    val current: CurrentDto? = null,
    @SerializedName("daily_units") val dailyUnits: DailyUnitsDto? = null,
    val daily: DailyDto? = null
)

data class CurrentUnitsDto(
    @SerializedName("temperature_2m") val temperature: String? = null,
    @SerializedName("relative_humidity_2m") val humidity: String? = null,
    @SerializedName("wind_speed_10m") val windSpeed: String? = null
)

data class CurrentDto(
    val time: String? = null,
    @SerializedName("temperature_2m") val temperature: Double? = null,
    @SerializedName("relative_humidity_2m") val humidity: Double? = null,
    @SerializedName("wind_speed_10m") val windSpeed: Double? = null,
    @SerializedName("weather_code") val weatherCode: Int? = null
)

data class DailyUnitsDto(
    @SerializedName("temperature_2m_max") val maxTemperature: String? = null,
    @SerializedName("temperature_2m_min") val minTemperature: String? = null
)

data class DailyDto(
    val time: List<String> = emptyList(),
    @SerializedName("weather_code") val weatherCode: List<Int> = emptyList(),
    @SerializedName("temperature_2m_max") val maxTemperature: List<Double> = emptyList(),
    @SerializedName("temperature_2m_min") val minTemperature: List<Double> = emptyList()
)

object OpenMeteoApi {
    private val converterFactory = GsonConverterFactory.create()

    val geocoding: GeocodingApi = Retrofit.Builder()
        .baseUrl("https://geocoding-api.open-meteo.com/")
        .addConverterFactory(converterFactory)
        .build()
        .create(GeocodingApi::class.java)

    val forecast: ForecastApi = Retrofit.Builder()
        .baseUrl("https://api.open-meteo.com/")
        .addConverterFactory(converterFactory)
        .build()
        .create(ForecastApi::class.java)
}
