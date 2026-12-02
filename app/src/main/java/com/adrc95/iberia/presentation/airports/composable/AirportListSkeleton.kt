package com.adrc95.iberia.presentation.airports.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.adrc95.iberia.presentation.core.composable.ShimmerBox
import com.adrc95.iberia.presentation.ui.theme.AppShapes

@Composable
internal fun AirportListSkeleton(
    modifier: Modifier = Modifier,
    rows: Int = 5,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = AppShapes.medium,
        shadowElevation = 1.dp,
    ) {
        Column {
            repeat(rows) { index ->
                SkeletonRow(index = index)
                if (index < rows - 1) {
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 14.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                    )
                }
            }
        }
    }
}

@Composable
private fun SkeletonRow(index: Int) {
    Row(
        modifier =
        Modifier
            .fillMaxWidth()
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ShimmerBox(
            modifier =
            Modifier
                .width(44.dp)
                .height(36.dp),
            shape = AppShapes.small,
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            ShimmerBox(
                modifier =
                Modifier
                    .fillMaxWidth(if (index % 2 == 0) 0.62f else 0.48f)
                    .height(15.dp),
            )
            ShimmerBox(
                modifier =
                Modifier
                    .fillMaxWidth(if (index % 2 == 0) 0.38f else 0.30f)
                    .height(11.dp),
            )
        }
    }
}
