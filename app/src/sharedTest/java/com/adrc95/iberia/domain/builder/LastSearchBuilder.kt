package com.adrc95.iberia.domain.builder

import com.adrc95.iberia.domain.model.LastSearch
import com.adrc95.iberia.domain.model.SavedAirport
import java.time.LocalDate

val MADRID: SavedAirport = SavedAirport(iata = "MAD", name = "Barajas", city = "Madrid", country = "España")
val MALAGA: SavedAirport = SavedAirport(iata = "AGP", name = "Costa del Sol", city = "Málaga", country = "España")
val OUTBOUND: LocalDate = LocalDate.of(2026, 12, 3)
val INBOUND: LocalDate = LocalDate.of(2026, 12, 7)

class LastSearchBuilder {
    var origin: SavedAirport? = MADRID
    var destination: SavedAirport? = MALAGA
    var outboundDate: LocalDate? = OUTBOUND
    var inboundDate: LocalDate? = INBOUND
    var isRoundTrip: Boolean = true

    fun withOrigin(origin: SavedAirport?) = apply { this.origin = origin }

    fun withDestination(destination: SavedAirport?) = apply { this.destination = destination }

    fun withOutboundDate(outboundDate: LocalDate?) = apply { this.outboundDate = outboundDate }

    fun withInboundDate(inboundDate: LocalDate?) = apply { this.inboundDate = inboundDate }

    fun withIsRoundTrip(isRoundTrip: Boolean) = apply { this.isRoundTrip = isRoundTrip }

    fun build() = LastSearch(
        origin = origin,
        destination = destination,
        outboundDate = outboundDate,
        inboundDate = inboundDate,
        isRoundTrip = isRoundTrip,
    )
}

fun lastSearch(block: LastSearchBuilder.() -> Unit = {}): LastSearch = LastSearchBuilder().apply(block).build()
