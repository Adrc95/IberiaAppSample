package com.adrc95.iberia.presentation.flights.preview

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.adrc95.iberia.domain.model.FlightLegType
import com.adrc95.iberia.presentation.core.model.AirportDisplayModel
import com.adrc95.iberia.presentation.flights.FlightResultsScreen
import com.adrc95.iberia.presentation.flights.FlightsViewModel
import com.adrc95.iberia.presentation.flights.model.FlightDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightLegDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightStatusDisplayModel
import com.adrc95.iberia.presentation.ui.theme.IberiaAppSampleTheme
import java.time.LocalDate
import kotlinx.collections.immutable.persistentListOf

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun FlightResultsPreview() {
    IberiaAppSampleTheme(darkTheme = false) {
        FlightResultsScreen(
            state = FlightsViewModel.FlightsUiState(
                leg = FlightLegType.Outbound,
                hasReturn = true,
                origin = MADRID,
                destination = VALENCIA,
                date = LocalDate.of(2026, 12, 3),
                returnDate = LocalDate.of(2026, 12, 7),
                flights = persistentListOf(
                    flight(
                        number = "UX 4063",
                        airline = "Air Europa",
                        aircraft = "Boeing 737-800",
                        status = FlightStatusDisplayModel.Scheduled,
                        departure = "07:00",
                        departureTerminal = "2",
                        arrival = "08:05",
                        durationMinutes = 65,
                    ),
                    flight(
                        number = "IB 1079",
                        airline = "Iberia",
                        aircraft = "Bombardier CRJ1000",
                        status = FlightStatusDisplayModel.Departed,
                        departure = "08:00",
                        departureTerminal = "4",
                        departureGate = "J50",
                        arrival = "09:05",
                        durationMinutes = 65,
                    ),
                    flight(
                        number = "IB 2606",
                        airline = "Iberia Express",
                        aircraft = "Airbus A320",
                        status = FlightStatusDisplayModel.Delayed,
                        departure = "12:05",
                        departureTerminal = "4",
                        departureGate = "H18",
                        arrival = "13:20",
                        durationMinutes = 75,
                    ),
                ),
                hasSearched = true,
            ),
            onBack = {},
            onRefresh = {},
            onLegSelected = {},
            onFlightClick = { _, _ -> },
            onOpenSettings = {},
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun FlightResultsLoadingPreview() {
    IberiaAppSampleTheme(darkTheme = false) {
        FlightResultsScreen(
            state = FlightsViewModel.FlightsUiState(
                origin = MADRID,
                destination = VALENCIA,
                date = LocalDate.of(2026, 12, 3),
                isLoading = true,
            ),
            onBack = {},
            onRefresh = {},
            onLegSelected = {},
            onFlightClick = { _, _ -> },
            onOpenSettings = {},
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun FlightResultsEmptyPreview() {
    IberiaAppSampleTheme(darkTheme = false) {
        FlightResultsScreen(
            state = FlightsViewModel.FlightsUiState(
                origin = MADRID,
                destination = VALENCIA,
                date = LocalDate.of(2026, 12, 3),
                hasSearched = true,
            ),
            onBack = {},
            onRefresh = {},
            onLegSelected = {},
            onFlightClick = { _, _ -> },
            onOpenSettings = {},
        )
    }
}

private fun flight(
    number: String,
    airline: String,
    aircraft: String,
    status: FlightStatusDisplayModel,
    departure: String,
    arrival: String,
    durationMinutes: Int,
    departureTerminal: String? = null,
    departureGate: String? = null,
): FlightDisplayModel = FlightDisplayModel(
    number = number,
    callSign = null,
    airline = airline,
    aircraft = aircraft,
    registration = null,
    status = status,
    departure = FlightLegDisplayModel(
        airportIata = "MAD",
        time = departure,
        terminal = departureTerminal,
        gate = departureGate,
    ),
    arrival = FlightLegDisplayModel(
        airportIata = "VLC",
        time = arrival,
        terminal = "1",
        gate = null,
    ),
    durationMinutes = durationMinutes,
)

private val MADRID = AirportDisplayModel(
    iata = "MAD",
    name = "Adolfo Suárez – Barajas",
    city = "Madrid",
    country = "España",
)

private val VALENCIA = AirportDisplayModel(
    iata = "VLC",
    name = "Valencia",
    city = "Valencia",
    country = "España",
)
