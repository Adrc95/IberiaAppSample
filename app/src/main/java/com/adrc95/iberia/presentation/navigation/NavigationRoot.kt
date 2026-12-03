package com.adrc95.iberia.presentation.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import com.adrc95.iberia.presentation.airports.AirportSelectRoute
import com.adrc95.iberia.presentation.dates.DateSelectionRoute
import com.adrc95.iberia.presentation.flights.FlightDetailRoute
import com.adrc95.iberia.presentation.flights.FlightDetailViewModel
import com.adrc95.iberia.presentation.flights.FlightResultsRoute
import com.adrc95.iberia.presentation.search.SearchScreen
import com.adrc95.iberia.presentation.search.SearchViewModel
import com.adrc95.iberia.presentation.settings.SettingsRoute

@Composable
fun NavigationRoot(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(Route.Search)
    val searchViewModel: SearchViewModel = hiltViewModel()
    val searchState by searchViewModel.uiState.collectAsStateWithLifecycle()

    BackHandler(enabled = backStack.size > 1) {
        backStack.removeLastOrNull()
    }

    NavItemDisplay(
        modifier = modifier,
        backStack = backStack,
        entryProvider =
        entryProvider {
            entry<Route.Search> {
                SearchScreen(
                    state = searchState,
                    onTripTypeChange = searchViewModel::onTripTypeChange,
                    onSwap = searchViewModel::onSwap,
                    onSearch = {
                        if (searchState.canSearch) {
                            backStack.add(Route.Flights)
                        }
                    },
                    onOriginClick = {
                        backStack.add(
                            Route.Airports(
                                field = AirportField.ORIGIN,
                                excludedIata = searchState.destination?.iata,
                            ),
                        )
                    },
                    onDestinationClick = {
                        backStack.add(
                            Route.Airports(
                                field = AirportField.DESTINATION,
                                excludedIata = searchState.origin?.iata,
                            ),
                        )
                    },
                    onDatesClick = { backStack.add(Route.Dates) },
                    onRecentFlightClick = { flight ->
                        backStack.add(
                            Route.FlightDetail(
                                number = flight.number,
                                date = flight.date.toString(),
                            ),
                        )
                    },
                    onDeleteRecent = searchViewModel::onRemoveRecentFlight,
                    onOpenSettings = { backStack.add(Route.Settings) },
                )
            }
            entry<Route.Airports> { route ->
                AirportSelectRoute(
                    excludedIata = route.excludedIata,
                    onBack = { backStack.removeLastOrNull() },
                    onAirportSelect = { airport ->
                        searchViewModel.onAirportSelected(route.field, airport)
                        backStack.removeLastOrNull()

                        val missingDestination =
                            route.field == AirportField.ORIGIN &&
                                searchState.destination == null

                        if (missingDestination) {
                            backStack.add(
                                Route.Airports(
                                    field = AirportField.DESTINATION,
                                    excludedIata = airport.iata,
                                ),
                            )
                        }
                    },
                )
            }
            entry<Route.Flights> {
                FlightResultsRoute(
                    onBack = { backStack.removeLastOrNull() },
                    onOpenSettings = { backStack.add(Route.Settings) },
                    onFlightClick = { number, date ->
                        backStack.add(Route.FlightDetail(number = number, date = date.toString()))
                    },
                )
            }
            entry<Route.FlightDetail> { route ->
                val viewModel = hiltViewModel<FlightDetailViewModel, FlightDetailViewModel.Factory>(
                    creationCallback = { factory -> factory.create(route) },
                )

                FlightDetailRoute(
                    viewModel = viewModel,
                    onBack = { backStack.removeLastOrNull() },
                    onOpenSettings = { backStack.add(Route.Settings) },
                )
            }
            entry<Route.Settings> {
                SettingsRoute(onBack = { backStack.removeLastOrNull() })
            }
            entry<Route.Dates> {
                DateSelectionRoute(
                    onBack = { backStack.removeLastOrNull() },
                    onConfirm = { start, end, isOneWay ->
                        searchViewModel.onDatesSelected(outbound = start, inbound = end, isOneWay = isOneWay)
                        backStack.removeLastOrNull()
                    },
                )
            }
        },
    )
}
