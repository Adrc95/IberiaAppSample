package com.adrc95.iberia.presentation.flights.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.adrc95.iberia.presentation.core.composable.ShimmerBox
import com.adrc95.iberia.presentation.ui.theme.AppShapes

@Composable
fun FlightListSkeleton(
    modifier: Modifier = Modifier,
    cards: Int = 3,
) {
    Column(modifier = modifier) {
        FlightFiltersSkeleton()
        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            repeat(cards) {
                FlightCardSkeleton()
            }
        }
    }
}

@Composable
private fun FlightFiltersSkeleton() {
    Row(
        modifier =
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        ShimmerBox(modifier = Modifier.width(84.dp).height(32.dp), shape = AppShapes.small)
        ShimmerBox(modifier = Modifier.width(96.dp).height(32.dp), shape = AppShapes.small)
        ShimmerBox(modifier = Modifier.width(88.dp).height(32.dp), shape = AppShapes.small)
    }
}

@Composable
private fun FlightCardSkeleton() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = AppShapes.medium,
        shadowElevation = 1.dp,
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Column(modifier = Modifier.weight(1f)) {
                    ShimmerBox(modifier = Modifier.width(96.dp).height(20.dp))
                    Spacer(modifier = Modifier.height(6.dp))
                    ShimmerBox(modifier = Modifier.width(72.dp).height(14.dp))
                    Spacer(modifier = Modifier.height(6.dp))
                    ShimmerBox(modifier = Modifier.width(150.dp).height(12.dp))
                }
                ShimmerBox(modifier = Modifier.width(86.dp).height(24.dp), shape = AppShapes.small)
            }

            Spacer(modifier = Modifier.height(12.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                shape = AppShapes.small,
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    ShimmerColumn()
                    ShimmerBox(
                        modifier =
                        Modifier
                            .weight(1f)
                            .padding(horizontal = 8.dp)
                            .height(2.dp),
                    )
                    ShimmerColumn(alignEnd = true)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            ShimmerBox(modifier = Modifier.width(180.dp).height(10.dp))
        }
    }
}

@Composable
private fun ShimmerColumn(alignEnd: Boolean = false) {
    Column(
        modifier = Modifier.width(84.dp),
        horizontalAlignment = if (alignEnd) Alignment.End else Alignment.Start,
    ) {
        ShimmerBox(modifier = Modifier.width(56.dp).height(10.dp))
        Spacer(modifier = Modifier.height(6.dp))
        ShimmerBox(modifier = Modifier.width(64.dp).height(20.dp))
        Spacer(modifier = Modifier.height(6.dp))
        ShimmerBox(modifier = Modifier.width(44.dp).height(10.dp))
    }
}
