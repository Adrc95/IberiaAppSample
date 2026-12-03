package com.adrc95.iberia.presentation.flights.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.AirplaneTicket
import androidx.compose.material.icons.filled.Business
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.adrc95.iberia.R
import com.adrc95.iberia.presentation.core.util.appLocale
import com.adrc95.iberia.presentation.flights.model.FlightDetailDisplayModel
import com.adrc95.iberia.presentation.ui.theme.AppShapes

@Composable
internal fun TechnicalCard(flight: FlightDetailDisplayModel) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = AppShapes.medium,
        shadowElevation = 1.dp,
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            SectionTitle(
                icon = Icons.AutoMirrored.Filled.AirplaneTicket,
                text = stringResource(id = R.string.flight_detail_aircraft),
            )
            Row(modifier = Modifier.fillMaxWidth()) {
                if (flight.aircraftModel.isNotBlank()) {
                    MetaColumn(
                        label = stringResource(id = R.string.flight_detail_model),
                        value = flight.aircraftModel,
                        modifier = Modifier.weight(1f),
                    )
                }
                if (flight.registration.isNotBlank()) {
                    MetaColumn(
                        label = stringResource(id = R.string.flight_detail_registration),
                        value = flight.registration,
                        modifier = Modifier.weight(1f),
                    )
                }
                if (flight.modeS.isNotBlank()) {
                    MetaColumn(
                        label = stringResource(id = R.string.flight_detail_mode_s),
                        value = flight.modeS,
                        modifier = Modifier.weight(1f),
                        alignEnd = true,
                    )
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.surfaceContainerHigh)

            SectionTitle(
                icon = Icons.Filled.Business,
                text = stringResource(id = R.string.flight_detail_operator),
            )
            DataRow(
                label = stringResource(id = R.string.flight_detail_operator),
                value = flight.operator,
            )
            DataRow(
                label = stringResource(id = R.string.flight_detail_codeshare),
                value = flight.codeshareLabel(),
            )
            DataRow(
                label = stringResource(id = R.string.flight_detail_cargo),
                value = stringResource(id = if (flight.isCargo) R.string.common_yes else R.string.common_no),
            )
        }
    }
}

@Composable
private fun SectionTitle(
    icon: ImageVector,
    text: String,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = MaterialTheme.colorScheme.primary,
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
        )
    }
}

@Composable
private fun DataRow(
    label: String,
    value: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Composable
internal fun FlightDetailDisplayModel.codeshareLabel(): String = when (codeshareStatus) {
    "IsOperator" -> stringResource(id = R.string.flight_detail_codeshare_operator, operator)
    "IsCodeshared" -> stringResource(id = R.string.flight_detail_codeshare_shared)
    else -> stringResource(id = R.string.common_no)
}

@Composable
internal fun FlightDetailDisplayModel.distanceLabel(): String = listOfNotNull(
    distanceKm?.let { stringResource(id = R.string.flight_detail_km, it.toThousands()) },
    distanceNm?.let { stringResource(id = R.string.flight_detail_nm, it.toThousands()) },
).joinToString(" · ")

private fun Int.toThousands(): String = String.format(appLocale, "%,d", this)
