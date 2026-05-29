# Ejercicio A4.4 Consumo datos mediante APIs

## Portada

Agregar la portada descargada de la plataforma de la materia.

## Descripcion de la app

**Titulo:** Clima Abierto

**Proposito:** Consultar el clima actual y el pronostico de 7 dias para una ciudad indicada por el usuario.

**Funcionalidad:** La app permite escribir el nombre de una ciudad, buscar sus coordenadas con la Geocoding API de Open-Meteo y despues consultar el pronostico con la Forecast API. Muestra temperatura actual, humedad, viento, condicion del clima y temperaturas minima/maxima de los siguientes dias.

**Icono de lanzamiento:** El icono se personalizo como un icono adaptativo de clima con fondo azul, sol y nube. Los archivos estan en:

- `app/src/main/res/drawable/ic_launcher_background.xml`
- `app/src/main/res/drawable/ic_launcher_foreground.xml`
- `app/src/main/res/mipmap-anydpi/ic_launcher.xml`

## Descripcion de la API utilizada

**Fuente:** Open-Meteo.

**Motivo de seleccion:** Es una API publica, accesible por HTTPS, con respuesta en JSON y sin necesidad de API key para uso no comercial basico. Esto facilita la demostracion porque no depende de credenciales privadas.

**Formato de datos:** JSON.

**APIs utilizadas:**

1. **Geocoding API**
   - Endpoint: `https://geocoding-api.open-meteo.com/v1/search`
   - Parametros principales: `name`, `count`, `language`, `format`.
   - Uso en la app: convierte el nombre de la ciudad en latitud y longitud.

2. **Forecast API**
   - Endpoint: `https://api.open-meteo.com/v1/forecast`
   - Parametros principales: `latitude`, `longitude`, `current`, `daily`, `timezone`, `forecast_days`.
   - Uso en la app: obtiene condiciones actuales y pronostico diario.

Ejemplo de URL de busqueda:

```text
https://geocoding-api.open-meteo.com/v1/search?name=Monterrey&count=1&language=es&format=json
```

Ejemplo de URL de pronostico:

```text
https://api.open-meteo.com/v1/forecast?latitude=25.6866&longitude=-100.3161&current=temperature_2m,relative_humidity_2m,wind_speed_10m,weather_code&daily=weather_code,temperature_2m_max,temperature_2m_min&timezone=auto&forecast_days=7
```

## Evidencias de ejecucion

Agregar capturas tomadas desde el emulador o dispositivo fisico.

| Evidencia | Captura | Explicacion |
| --- | --- | --- |
| Pantalla inicial | Insertar captura | Se muestra la app Clima Abierto con el buscador de ciudad. |
| Carga de datos | Insertar captura | Al presionar Consultar clima, la app muestra el estado de carga mientras consume la API. |
| Resultado | Insertar captura | Se muestran clima actual, humedad, viento y pronostico de 7 dias. |
| Error controlado | Insertar captura | Al escribir una ciudad inexistente o quitar Internet, la app muestra un mensaje sin cerrarse. |

## Datos de la IA utilizada

Se utilizo ChatGPT/Codex como apoyo para generar y revisar el proyecto Android. Lo preferi porque permite trabajar con codigo Kotlin, Gradle y Jetpack Compose dentro del mismo proyecto, ademas de explicar errores de compilacion y proponer correcciones. Tambien ayudo a documentar el proceso y organizar el reporte.

## Historial de prompts utilizados

| No. | Prompt enviado | Objetivo | Resultado obtenido |
| --- | --- | --- | --- |
| 1 | "Ayudame a crear el siguiente proyecto: Programacion de Dispositivos Moviles para Android, Ejercicio A4.4 Consumo datos mediante APIs..." | Pedir apoyo para crear una app Android que consumiera datos desde una API externa. | Se analizo el enunciado, se reviso el proyecto existente y se decidio desarrollar una app de clima. |
| 2 | "Revisa el proyecto y adapta la app al ejercicio A4.4." | Entender la estructura inicial del proyecto Android. | Se encontro una plantilla de Jetpack Compose con `MainActivity.kt`, Gradle y recursos basicos. |
| 3 | "Elige una API sencilla para la app." | Seleccionar una API adecuada para la practica. | Se eligio Open-Meteo porque es publica, responde en JSON y no requiere API key. |
| 4 | "Crea la app para consultar el clima usando esa API." | Implementar el consumo de datos externos. | Se agregaron Retrofit, Gson, coroutines y ViewModel. Tambien se agrego el permiso de Internet. |
| 5 | "Crea la capa de datos para conectarse a la API." | Separar el codigo de conexion HTTP de la interfaz. | Se crearon `OpenMeteoApi.kt` y `WeatherRepository.kt`. |
| 6 | "Crea una pantalla en Compose para buscar ciudad y mostrar resultados." | Reemplazar la pantalla de ejemplo por una interfaz funcional. | Se implemento buscador, estado de carga, estado de error, clima actual y pronostico de 7 dias. |
| 7 | "Personaliza el nombre y el icono de la app." | Cumplir el requisito de nombre e icono de lanzamiento. | La app se llamo `Clima Abierto` y se creo un icono adaptativo con sol y nube. |
| 8 | "Compila y corrige errores." | Verificar que el proyecto funcionara correctamente. | Se detecto que la terminal no encontraba Java y se uso el JBR incluido en Android Studio. Despues se corrigio un conflicto de plugin Kotlin en Gradle. |
| 9 | "Genera el reporte del proyecto." | Documentar el desarrollo segun los puntos solicitados por la actividad. | Se creo `REPORTE_A44.md` con descripcion, API utilizada, evidencias, problemas, codigo y conclusion. |
| 10 | "Historial de promts porfas." | Agregar al reporte la lista de prompts usados durante el desarrollo. | Se agrego esta tabla con el historial resumido de prompts, objetivos y resultados. |

## Proceso realizado para el desarrollo

| Paso | Prompt o accion | Resultado |
| --- | --- | --- |
| 1 | "Ayudame a crear el siguiente proyecto..." junto con el enunciado del ejercicio A4.4. | Se identifico que se necesitaba una app Android que consumiera una API externa. |
| 2 | Se reviso el proyecto existente en Android Studio. | Se encontro una plantilla Compose vacia con `MainActivity.kt` mostrando "Hello Android". |
| 3 | Se eligio Open-Meteo como API. | La app no requiere llave privada y puede consultarse en clase sin configurar credenciales. |
| 4 | Se agregaron dependencias en Gradle. | Se agrego Retrofit, Gson Converter, coroutines y ViewModel para llamadas HTTP asincronas. |
| 5 | Se agrego permiso de Internet. | `AndroidManifest.xml` incluye `<uses-permission android:name="android.permission.INTERNET" />`. |
| 6 | Se implemento la capa de datos. | `OpenMeteoApi.kt` define los endpoints y `WeatherRepository.kt` transforma JSON en modelos utiles para la UI. |
| 7 | Se implemento el ViewModel. | `WeatherViewModel.kt` maneja estado de busqueda, carga, error y resultado. |
| 8 | Se reemplazo la pantalla inicial. | `MainActivity.kt` ahora muestra buscador, clima actual, metricas y pronostico de 7 dias. |
| 9 | Se personalizo el icono. | Se cambio el icono de Android por un icono adaptativo de clima. |
| 10 | Se compilo el proyecto. | `assembleDebug` termino con `BUILD SUCCESSFUL`. |
| 11 | Se ejecutaron pruebas unitarias. | `testDebugUnitTest` termino con `BUILD SUCCESSFUL`. |

## Problemas encontrados y solucion

| Problema | Solucion |
| --- | --- |
| La terminal no encontraba Java Runtime. | Se uso el JBR incluido en Android Studio con `JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"`. |
| Al agregar `org.jetbrains.kotlin.android`, Gradle marco extension `kotlin` duplicada. | Se quito ese plugin porque el proyecto ya registra Kotlin con la configuracion actual de AGP/Compose. |
| La app necesitaba Internet para consultar la API. | Se agrego el permiso `android.permission.INTERNET` en el manifest. |
| La busqueda podia fallar si la ciudad no existia. | Se agrego manejo de error para mostrar un mensaje en pantalla. |

## Bloques de codigo donde se accede a la API

Archivo: `app/src/main/java/actividad/a44/data/OpenMeteoApi.kt`

```kotlin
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
```

**Explicacion:** Retrofit usa las anotaciones `@GET` para indicar la ruta del endpoint y `@Query` para enviar parametros en la URL. Las funciones son `suspend`, por lo que se ejecutan dentro de una coroutine sin bloquear la interfaz.

Archivo: `app/src/main/java/actividad/a44/data/WeatherRepository.kt`

```kotlin
val location = geocodingApi.searchCity(cleanCity).results.firstOrNull()
    ?: throw IllegalArgumentException("No se encontro una ciudad con ese nombre.")

val forecast = forecastApi.getForecast(
    latitude = location.latitude,
    longitude = location.longitude
)
```

**Explicacion:** Primero se obtiene la ciudad y sus coordenadas. Luego esas coordenadas se usan para consultar el pronostico. El repositorio separa la logica de datos de la interfaz.

## Conclusion

**Temas nuevos aprendidos:**

- Consumo de APIs REST desde Android.
- Uso de Retrofit para peticiones HTTP.
- Parseo de JSON a data classes con Gson.
- Manejo de permisos en `AndroidManifest.xml`.
- Uso de `ViewModel`, `StateFlow` y coroutines.
- Manejo de estados de UI: carga, exito y error.
- Creacion de iconos adaptativos.

**Autoevaluacion:** Me califico con 95/100 porque la app consume una API real, maneja errores, tiene interfaz funcional y esta documentada. Como mejora futura agregaria ubicacion GPS del usuario y mas pruebas automatizadas.

## Forma de acceder al proyecto en GitHub

Cuando se cree el repositorio en GitHub, agregar aqui la URL:

```text
https://github.com/usuario/clima-abierto-a44
```

Comandos sugeridos:

```bash
git init
git add .
git commit -m "Ejercicio A4.4 consumo de API"
git branch -M main
git remote add origin https://github.com/usuario/clima-abierto-a44.git
git push -u origin main
```

Despues, compartir el repositorio con el docente desde Settings > Collaborators en GitHub.

## Referencias bibliograficas

- Open-Meteo. Weather Forecast API Documentation. https://open-meteo.com/en/docs
- Open-Meteo. Geocoding API Documentation. https://open-meteo.com/en/docs/geocoding-api
- Square. Retrofit Documentation. https://square.github.io/retrofit/
- Android Developers. Get data from the internet with Kotlin and Compose. https://developer.android.com/codelabs/basic-android-kotlin-compose-getting-data-internet
