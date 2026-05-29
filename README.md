# Clima Abierto

Proyecto Android para el ejercicio A4.4 de Programacion de Dispositivos Moviles para Android.

La app consulta datos de clima usando la API publica de Open-Meteo. Primero busca las coordenadas de una ciudad con la Geocoding API y despues obtiene condiciones actuales y pronostico de 7 dias con la Forecast API.

## Funcionalidades

- Busqueda de clima por ciudad.
- Consumo de dos endpoints externos con Retrofit.
- Parseo de JSON con Gson.
- Estados de carga, error y resultado en Jetpack Compose.
- Pronostico de 7 dias con temperatura minima, maxima y descripcion.
- Icono adaptativo personalizado.

## API utilizada

- Geocoding API: `https://geocoding-api.open-meteo.com/v1/search`
- Forecast API: `https://api.open-meteo.com/v1/forecast`

Open-Meteo no requiere API key para uso no comercial basico.

## Ejecutar

1. Abrir este directorio en Android Studio.
2. Esperar a que Gradle sincronice dependencias.
3. Ejecutar la app en un emulador o dispositivo con Internet.

Desde terminal en esta Mac, si no hay Java global instalado, se puede compilar usando el JBR incluido en Android Studio:

```bash
JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home" ./gradlew assembleDebug
```

## Estructura principal

- `app/src/main/java/actividad/a44/MainActivity.kt`: interfaz en Compose.
- `app/src/main/java/actividad/a44/WeatherViewModel.kt`: estado de UI y llamadas asincronas.
- `app/src/main/java/actividad/a44/data/OpenMeteoApi.kt`: definicion de servicios Retrofit.
- `app/src/main/java/actividad/a44/data/WeatherRepository.kt`: logica de consulta y conversion de datos.
- `app/src/main/AndroidManifest.xml`: permiso de Internet y actividad principal.
- `REPORTE_A44.md`: borrador del reporte solicitado.

