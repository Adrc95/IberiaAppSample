package com.adrc95.iberia.presentation.builder

import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.presentation.search.model.RecentFlightDisplayModel
import java.time.LocalDate

class RecentFlightDisplayModelBuilder {
    var number: String = "IB 3137"
    var date: LocalDate = OUTBOUND
    var route: String = "Madrid (MAD) → Málaga (AGP)"
    var schedule: String = "03 Diciembre · 20:40"
    var aircraftModel: String = "Airbus A320"

    fun withNumber(number: String) = apply { this.number = number }

    fun withDate(date: LocalDate) = apply { this.date = date }

    fun withRoute(route: String) = apply { this.route = route }

    fun withSchedule(schedule: String) = apply { this.schedule = schedule }

    fun withAircraftModel(aircraftModel: String) = apply { this.aircraftModel = aircraftModel }

    fun build() = RecentFlightDisplayModel(
        number = number,
        date = date,
        route = route,
        schedule = schedule,
        aircraftModel = aircraftModel,
    )
}

fun recentFlightDisplay(block: RecentFlightDisplayModelBuilder.() -> Unit = {}): RecentFlightDisplayModel =
    RecentFlightDisplayModelBuilder().apply(block).build()
