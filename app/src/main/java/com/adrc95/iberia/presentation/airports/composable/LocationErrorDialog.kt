package com.adrc95.iberia.presentation.airports.composable

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.adrc95.iberia.R
import com.adrc95.iberia.presentation.airports.model.LocationDestination
import com.adrc95.iberia.presentation.airports.model.LocationErrorDisplayModel

@Composable
fun LocationErrorDialog(
    error: LocationErrorDisplayModel,
    onDismiss: () -> Unit,
    onOpenSettings: (LocationDestination) -> Unit,
) {
    val destination = error.destination

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface,
        title = { Text(text = stringResource(id = error.title)) },
        text = { Text(text = stringResource(id = error.description)) },
        confirmButton = {
            TextButton(
                onClick = {
                    onDismiss()
                    destination?.let(onOpenSettings)
                },
            ) {
                Text(text = stringResource(id = error.action))
            }
        },
        dismissButton = {
            if (destination != null) {
                TextButton(onClick = onDismiss) {
                    Text(text = stringResource(id = R.string.action_cancel))
                }
            }
        },
    )
}
