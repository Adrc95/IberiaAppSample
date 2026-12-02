# IberiaAppSample

<details open>
<summary><b>Español</b></summary>

Aplicación Android desarrollada como parte de una prueba técnica para Iberia.

El objetivo es crear una aplicación para consultar vuelos de una forma sencilla. Permite seleccionar un aeropuerto de origen y otro de destino, elegir las fechas del viaje, consultar los vuelos disponibles y acceder a toda la información de cada vuelo.

También incluye la búsqueda de aeropuertos por nombre y la posibilidad de utilizar la ubicación del dispositivo para encontrar los más cercanos.

## API utilizada

Para obtener la información de aeropuertos y vuelos he utilizado [AeroDataBox](https://rapidapi.com/aedbx-aedbx/api/aerodatabox), a través de RapidAPI.

He elegido esta API porque permite trabajar con datos reales de aeropuertos y vuelos mediante peticiones REST, sin necesidad de desarrollar un backend propio.

Estas son las consultas que utiliza la aplicación:

| Funcionalidad | Endpoint |
|---|---|
| Buscar aeropuertos por nombre | `GET airports/search/term?q={term}` |
| Buscar aeropuertos cercanos | `GET airports/search/location?lat={lat}&lon={lon}` |
| Consultar salidas de un aeropuerto | `GET flights/airports/iata/{iata}/{from}/{to}` |
| Consultar un vuelo concreto | `GET flights/number/{number}/{date}?withAircraftImage=true` |

La clave de RapidAPI se configura en el archivo `local.properties` y no se incluye en el repositorio:

```properties
RAPIDAPI_KEY=tu_clave
```

Si no se ha configurado una clave, la aplicación sigue arrancando, pero muestra el error correspondiente cuando intenta cargar información.

La API tiene un límite de peticiones en su plan gratuito. Cuando se alcanza ese límite, la aplicación informa de ello y muestra el tiempo de espera.

## Cómo ejecutar el proyecto

Para ejecutar la aplicación necesitas:

- JDK 17 o superior.
- Un dispositivo Android o emulador con Android 7.0 (API 24) o superior.

Comandos principales:

```bash
# Compilar e instalar la aplicación
./gradlew installDebug

# Ejecutar los tests unitarios
./gradlew testDebugUnitTest

# Ejecutar los tests instrumentados y de interfaz
./gradlew connectedDebugAndroidTest

# Comprobar el estilo del código
./gradlew ktlintCheck
```

### Ktlint y hook de Git

El estilo se comprueba con [ktlint](https://github.com/ktlint/ktlint), configurado en `.editorconfig`.

El repositorio incluye un hook de pre-commit (`.githooks/pre-commit`) que formatea el código, vuelve a añadir los ficheros modificados y aborta el commit si `ktlintCheck` falla. Se activa una vez por clon:

```bash
git config core.hooksPath .githooks
```

Si necesitas saltarlo en un commit puntual: `git commit --no-verify`.

## Organización del proyecto

He organizado el código separando la interfaz, la lógica de la aplicación y todo lo relacionado con los datos.

La idea es que cada parte tenga una responsabilidad clara y que los cambios en una no afecten innecesariamente a las demás.

```text
presentation/  Pantallas, ViewModels y navegación
domain/        Modelos, casos de uso e interfaces
data/          Repositorios y gestión de datos
framework/     Retrofit, Room, DataStore y ubicación
di/            Configuración de dependencias con Hilt
```

Para la interfaz he utilizado Jetpack Compose y Material 3. La navegación se gestiona con Navigation 3 y los ViewModels siguen el patrón MVVM.

También he utilizado Hilt para gestionar las dependencias entre las distintas partes de la aplicación.

## Algunas decisiones durante el desarrollo

### Caché de datos

Una de las cosas que he tenido en cuenta es evitar hacer peticiones a la API cuando ya tenemos los datos disponibles.

Para ello he implementado una pequeña caché en memoria (`TtlCache`) que guarda temporalmente los resultados de las consultas.

Los tiempos que he establecido son:

| Información | Clave utilizada | Tiempo |
|---|---|---|
| Búsqueda de aeropuertos | Término normalizado | 5 minutos |
| Aeropuertos cercanos | Coordenadas redondeadas | 5 minutos |
| Vuelos de una ruta y fecha | Origen, destino y fecha | 2 minutos |
| Detalles de un vuelo | Número y fecha | 2 minutos |

Si el usuario vuelve a consultar algo que sigue guardado, se utiliza ese resultado sin realizar otra petición.

Cuando los datos caducan, se vuelven a consultar y se actualiza la caché. Los errores no se guardan.

Además, los últimos cinco vuelos consultados se almacenan en Room para poder recuperarlos posteriormente.

### Búsquedas y cancelación de peticiones

En la búsqueda de aeropuertos he añadido un pequeño retraso de 300 ms (`debounce`) antes de realizar la consulta.

Así evitamos enviar una petición a la API por cada letra que escribe el usuario.

También he tenido en cuenta que, si empieza a escribir una búsqueda nueva mientras otra sigue en curso, la anterior se cancela automáticamente mediante `flatMapLatest`.

Como las peticiones se realizan con Retrofit y OkHttp utilizando funciones suspend, la cancelación también llega a la petición HTTP y no se limita a ignorar el resultado cuando termina.

Por otro lado, utilizo `stateIn(WhileSubscribed)` para que las búsquedas dejen de ejecutarse cuando la pantalla ya no está observando los datos.

He añadido un test para comprobar que una búsqueda anterior se cancela cuando llega una nueva.

### Otros detalles

- **Consultas de vuelos de 12 horas:** la API tiene una limitación en el intervalo de consulta, así que he dividido las búsquedas en ventanas de 12 horas y combinado los resultados.
- **Respuestas sin contenido:** cuando la API devuelve un código 204, se interpreta como una lista vacía en lugar de tratarlo como un error.
- **Información real:** la API no proporciona datos como el precio del billete o el número de pasajeros, por lo que he preferido no mostrar información inventada.

## Cómo funciona la aplicación

El recorrido principal de la aplicación es el siguiente:

1. El usuario introduce el aeropuerto de origen y el de destino.
2. Puede buscar aeropuertos escribiendo su nombre o consultar los que tiene cerca.
3. Selecciona las fechas del viaje.
4. La aplicación muestra los vuelos disponibles.
5. Al seleccionar un vuelo, puede consultar toda su información.

En la pantalla de detalle se muestra información como:

- Número de vuelo y aerolínea.
- Estado del vuelo.
- Itinerario.
- Terminal y puerta de embarque.
- Tipo de aeronave.
- Matrícula y código Mode-S.
- Distancia y operador.

La pantalla inicial está centrada en la búsqueda de vuelos, ya que es el objetivo principal de la aplicación. La búsqueda de aeropuertos tiene su propia pantalla y se puede acceder a ella desde el formulario inicial.

## Capturas de pantalla

### Modo claro

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/search.png" height="500" alt="Pantalla de búsqueda" /><br/><b>Búsqueda</b></td>
    <td align="center"><img src="docs/screenshots/airports.png" height="500" alt="Búsqueda de aeropuertos" /><br/><b>Aeropuertos</b></td>
    <td align="center"><img src="docs/screenshots/dates.png" height="500" alt="Selección de fechas" /><br/><b>Fechas</b></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/flights.png" height="500" alt="Resultados de vuelos" /><br/><b>Vuelos</b></td>
    <td align="center"><img src="docs/screenshots/detail.png" height="500" alt="Detalle del vuelo" /><br/><b>Detalle</b></td>
    <td align="center"><img src="docs/screenshots/settings.png" height="500" alt="Ajustes" /><br/><b>Ajustes</b></td>
  </tr>
</table>

### Modo oscuro

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/search_dark.png" height="500" alt="Pantalla de búsqueda en modo oscuro" /><br/><b>Búsqueda</b></td>
    <td align="center"><img src="docs/screenshots/airports_dark.png" height="500" alt="Búsqueda de aeropuertos en modo oscuro" /><br/><b>Aeropuertos</b></td>
    <td align="center"><img src="docs/screenshots/dates_dark.png" height="500" alt="Selección de fechas en modo oscuro" /><br/><b>Fechas</b></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/flights_dark.png" height="500" alt="Resultados de vuelos en modo oscuro" /><br/><b>Vuelos</b></td>
    <td align="center"><img src="docs/screenshots/detail_dark.png" height="500" alt="Detalle del vuelo en modo oscuro" /><br/><b>Detalle</b></td>
    <td align="center"><img src="docs/screenshots/settings_dark.png" height="500" alt="Ajustes en modo oscuro" /><br/><b>Ajustes</b></td>
  </tr>
</table>

## Tests

He dedicado bastante atención a comprobar que las distintas partes de la aplicación funcionan correctamente, tanto de forma individual como en conjunto.

Actualmente el proyecto cuenta con **237 tests**:

### Tests unitarios (171)

Comprueban principalmente:

- Casos de uso y lógica de negocio.
- Funcionamiento de los repositorios.
- ViewModels.
- Conversiones de datos (mappers).
- Caché y otras utilidades.

Para estas pruebas he utilizado repositorios simulados, MockK y Turbine.

### Tests instrumentados (66)

Comprueban el funcionamiento de:

- Room utilizando una base de datos en memoria.
- DataStore.
- Peticiones de red mediante MockWebServer.
- Comportamiento de la caché.
- Las seis pantallas de la aplicación utilizando Compose Test.

Para evitar repetir código entre pruebas, he agrupado los builders, fakes y otras utilidades compartidas en `app/src/sharedTest`.

## Integración continua (CI)

El repositorio incluye un workflow de GitHub Actions (`.github/workflows/ci.yml`) que se ejecuta en cada push a `master` y en cada pull request contra `master`. También se puede lanzar manualmente desde la pestaña Actions (`workflow_dispatch`).

Lanza estos jobs en paralelo:

- **Tests unitarios:** `./gradlew :app:testDebugUnitTest` y publica los resultados JUnit.
- **Build:** ensambla el APK de debug (`:app:assembleDebug`) y lo sube como artefacto.
- **Análisis estático:** `./gradlew :app:ktlintCheck` para comprobar el estilo.
- **Tests instrumentados:** `connectedDebugAndroidTest` en un emulador Android (API 24) con snapshot de AVD cacheado. Cubre las pantallas con Compose Test, Room en memoria, DataStore y la red con MockWebServer.

Un push mientras hay una ejecución en curso cancela la anterior (`concurrency` con `cancel-in-progress`).

</details>

<details>
<summary><b>English</b></summary>

Android application developed as part of a technical test for Iberia.

The goal is to build an app to look up flights in a simple way. It lets you pick an origin and a destination airport, choose the travel dates, see the available flights and open all the information for each flight.

It also includes airport search by name and the option to use the device location to find the nearest ones.

## API

To get airport and flight information I used [AeroDataBox](https://rapidapi.com/aedbx-aedbx/api/aerodatabox), through RapidAPI.

I chose this API because it provides real airport and flight data over REST, without the need to build my own backend.

These are the requests the app makes:

| Feature | Endpoint |
|---|---|
| Search airports by name | `GET airports/search/term?q={term}` |
| Search nearby airports | `GET airports/search/location?lat={lat}&lon={lon}` |
| Get an airport's departures | `GET flights/airports/iata/{iata}/{from}/{to}` |
| Get a single flight | `GET flights/number/{number}/{date}?withAircraftImage=true` |

The RapidAPI key is set in `local.properties` and is not committed to the repository:

```properties
RAPIDAPI_KEY=your_key
```

If no key is configured, the app still starts but shows the corresponding error when it tries to load information.

The API has a request limit on its free plan. When that limit is reached, the app reports it and shows the waiting time.

## How to run the project

To run the app you need:

- JDK 17 or higher.
- An Android device or emulator running Android 7.0 (API 24) or higher.

Main commands:

```bash
# Build and install the app
./gradlew installDebug

# Run the unit tests
./gradlew testDebugUnitTest

# Run the instrumented and UI tests
./gradlew connectedDebugAndroidTest

# Check the code style
./gradlew ktlintCheck
```

### Ktlint and Git hook

Code style is checked with [ktlint](https://github.com/ktlint/ktlint), configured in `.editorconfig`.

The repository includes a pre-commit hook (`.githooks/pre-commit`) that formats the code, re-stages the modified files and aborts the commit if `ktlintCheck` fails. Enable it once per clone:

```bash
git config core.hooksPath .githooks
```

If you need to skip it for a single commit: `git commit --no-verify`.

## Project organisation

I organised the code separating the UI, the app logic and everything related to data.

The idea is that each part has a clear responsibility and that changes in one do not unnecessarily affect the others.

```text
presentation/  Screens, ViewModels and navigation
domain/        Models, use cases and interfaces
data/          Repositories and data handling
framework/     Retrofit, Room, DataStore and location
di/            Dependency setup with Hilt
```

For the UI I used Jetpack Compose and Material 3. Navigation is handled with Navigation 3 and the ViewModels follow the MVVM pattern.

I also used Hilt to manage dependencies between the different parts of the app.

## Some decisions made along the way

### Data cache

One of the things I kept in mind is avoiding API calls when the data is already available.

To do that I implemented a small in-memory cache (`TtlCache`) that temporarily stores the results of the requests.

The times I set are:

| Information | Key used | Time |
|---|---|---|
| Airport search | Normalised term | 5 minutes |
| Nearby airports | Rounded coordinates | 5 minutes |
| Flights for a route and date | Origin, destination and date | 2 minutes |
| Flight details | Number and date | 2 minutes |

If the user searches again for something that is still stored, that result is used without another request.

When the data expires, it is fetched again and the cache is updated. Errors are not stored.

In addition, the last five queried flights are stored in Room so they can be retrieved later.

### Searches and request cancellation

In the airport search I added a short 300 ms delay (`debounce`) before making the request.

That way we avoid sending an API request for every letter the user types.

I also took into account that, if a new search starts while another one is still running, the previous one is cancelled automatically through `flatMapLatest`.

Since requests are made with Retrofit and OkHttp using suspend functions, the cancellation also reaches the HTTP request and is not limited to ignoring the result when it finishes.

I also use `stateIn(WhileSubscribed)` so the searches stop running when the screen is no longer observing the data.

I added a test to check that a previous search is cancelled when a new one arrives.

### Other details

- **12-hour flight queries:** the API limits the query interval, so I split searches into 12-hour windows and merged the results.
- **Empty responses:** when the API returns a 204 status, it is treated as an empty list instead of an error.
- **Real information:** the API does not provide data such as ticket price or passenger count, so I preferred not to show made-up information.

## How the app works

The main flow of the app is:

1. The user enters the origin and destination airports.
2. They can search airports by typing a name or check the ones nearby.
3. They choose the travel dates.
4. The app shows the available flights.
5. Tapping a flight opens all of its information.

The detail screen shows information such as:

- Flight number and airline.
- Flight status.
- Itinerary.
- Terminal and boarding gate.
- Aircraft type.
- Registration and Mode-S code.
- Distance and operator.

The first screen focuses on flight search, as it is the main purpose of the app. Airport search has its own screen and can be reached from the initial form.

## Screenshots

### Light mode

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/search.png" height="500" alt="Search screen" /><br/><b>Search</b></td>
    <td align="center"><img src="docs/screenshots/airports.png" height="500" alt="Airport search screen" /><br/><b>Airports</b></td>
    <td align="center"><img src="docs/screenshots/dates.png" height="500" alt="Date selection screen" /><br/><b>Dates</b></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/flights.png" height="500" alt="Flight results screen" /><br/><b>Flights</b></td>
    <td align="center"><img src="docs/screenshots/detail.png" height="500" alt="Flight detail screen" /><br/><b>Detail</b></td>
    <td align="center"><img src="docs/screenshots/settings.png" height="500" alt="Settings screen" /><br/><b>Settings</b></td>
  </tr>
</table>

### Dark mode

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/search_dark.png" height="500" alt="Search screen in dark mode" /><br/><b>Search</b></td>
    <td align="center"><img src="docs/screenshots/airports_dark.png" height="500" alt="Airport search screen in dark mode" /><br/><b>Airports</b></td>
    <td align="center"><img src="docs/screenshots/dates_dark.png" height="500" alt="Date selection screen in dark mode" /><br/><b>Dates</b></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/flights_dark.png" height="500" alt="Flight results screen in dark mode" /><br/><b>Flights</b></td>
    <td align="center"><img src="docs/screenshots/detail_dark.png" height="500" alt="Flight detail screen in dark mode" /><br/><b>Detail</b></td>
    <td align="center"><img src="docs/screenshots/settings_dark.png" height="500" alt="Settings screen in dark mode" /><br/><b>Settings</b></td>
  </tr>
</table>

## Tests

I put a lot of attention into checking that the different parts of the app work correctly, both on their own and together.

The project currently has **237 tests**:

### Unit tests (171)

They mainly check:

- Use cases and business logic.
- Repository behaviour.
- ViewModels.
- Data conversions (mappers).
- Cache and other utilities.

For these tests I used simulated repositories, MockK and Turbine.

### Instrumented tests (66)

They check the behaviour of:

- Room using an in-memory database.
- DataStore.
- Network requests through MockWebServer.
- Cache behaviour.
- The six screens of the app using Compose Test.

To avoid repeating code between tests, I grouped builders, fakes and other shared utilities in `app/src/sharedTest`.

## Continuous Integration (CI)

The repository includes a GitHub Actions workflow (`.github/workflows/ci.yml`) that runs on every push to `master` and on every pull request targeting `master`. It can also be triggered manually from the Actions tab (`workflow_dispatch`).

It runs these jobs in parallel:

- **Unit tests:** `./gradlew :app:testDebugUnitTest` and publishes the JUnit results.
- **Build:** assembles the debug APK (`:app:assembleDebug`) and uploads it as an artifact.
- **Static analysis:** `./gradlew :app:ktlintCheck` to enforce the code style.
- **Instrumented tests:** `connectedDebugAndroidTest` on an Android emulator (API 24) with a cached AVD snapshot. It covers the Compose screens, in-memory Room, DataStore and the network with MockWebServer.

A push while a run is in progress cancels the previous run (`concurrency` with `cancel-in-progress`).

</details>
