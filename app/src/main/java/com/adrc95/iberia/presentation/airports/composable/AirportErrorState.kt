package com.adrc95.iberia.presentation.airports.composable

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlightTakeoff
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.adrc95.iberia.R
import com.adrc95.iberia.domain.exception.AppError

@Composable
internal fun AirportErrorState(
    error: AppError,
    onRetry: () -> Unit,
) {
    val message = error.toMessage()
    val args = message.args.toTypedArray()

    Column(
        modifier =
        Modifier
            .fillMaxWidth()
            .padding(
                top = 48.dp,
                bottom = 24.dp,
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Box(
            modifier =
            Modifier
                .size(48.dp)
                .background(MaterialTheme.colorScheme.errorContainer, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Filled.FlightTakeoff,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = MaterialTheme.colorScheme.onErrorContainer,
            )
        }
        Text(
            text = stringResource(id = message.title),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
        )
        Text(
            text = stringResource(id = message.description, *args),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.outline,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp),
        )
        if (message.canRetry) {
            Button(onClick = onRetry) {
                Text(text = stringResource(id = R.string.action_retry))
            }
        }
    }
}

private data class ErrorMessage(
    @param:StringRes val title: Int,
    @param:StringRes val description: Int,
    val args: List<Any> = emptyList(),
    val canRetry: Boolean = true,
)

private fun AppError.toMessage(): ErrorMessage = when (this) {
    is AppError.Connectivity ->
        ErrorMessage(
            title = R.string.error_connectivity_title,
            description = R.string.error_connectivity_hint,
        )

    is AppError.RateLimited ->
        ErrorMessage(
            title = R.string.error_rate_limited_title,
            description =
            if (retryAfterSeconds != null) {
                R.string.error_rate_limited_retry
            } else {
                R.string.error_rate_limited_hint
            },
            args = listOfNotNull(retryAfterSeconds),
        )

    is AppError.MissingCredentials ->
        ErrorMessage(
            title = R.string.error_missing_key_title,
            description = R.string.error_missing_key_hint,
            canRetry = false,
        )

    is AppError.Server ->
        ErrorMessage(
            title = R.string.error_server_title,
            description = R.string.error_server_hint,
            args = listOf(code),
        )

    is AppError.Unknown ->
        ErrorMessage(
            title = R.string.error_unknown_title,
            description = R.string.error_unknown_hint,
        )
}
