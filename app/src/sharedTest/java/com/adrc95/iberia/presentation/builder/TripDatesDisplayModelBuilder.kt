package com.adrc95.iberia.presentation.builder

import com.adrc95.iberia.presentation.search.model.TripDatesDisplayModel

class TripDatesDisplayModelBuilder {
    var outboundDay: String = "3 dic"
    var outboundWeekday: String = "jue"
    var inboundDay: String = "7 dic"
    var inboundWeekday: String = "lun"

    fun withOutboundDay(outboundDay: String) = apply { this.outboundDay = outboundDay }

    fun withOutboundWeekday(outboundWeekday: String) = apply { this.outboundWeekday = outboundWeekday }

    fun withInboundDay(inboundDay: String) = apply { this.inboundDay = inboundDay }

    fun withInboundWeekday(inboundWeekday: String) = apply { this.inboundWeekday = inboundWeekday }

    fun build() = TripDatesDisplayModel(
        outboundDay = outboundDay,
        outboundWeekday = outboundWeekday,
        inboundDay = inboundDay,
        inboundWeekday = inboundWeekday,
    )
}

fun tripDatesDisplay(block: TripDatesDisplayModelBuilder.() -> Unit = {}): TripDatesDisplayModel =
    TripDatesDisplayModelBuilder().apply(block).build()
