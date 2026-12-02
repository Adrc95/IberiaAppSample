package com.adrc95.iberia.presentation.core.composable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import com.adrc95.iberia.R
import com.adrc95.iberia.presentation.core.TestTags

@Composable
fun AppToolbar(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String? = null,
    actions: @Composable RowScope.() -> Unit = {},
    centerAligned: Boolean = true,
    showDivider: Boolean = true,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerLowest,
    titleColor: Color = MaterialTheme.colorScheme.onSurface,
    subtitleColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    iconColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    titleStyle: TextStyle = MaterialTheme.typography.titleLarge,
    onBackClick: (() -> Unit)? = null,
) {
    val titleContent: @Composable () -> Unit = {
        Column(
            horizontalAlignment = if (centerAligned) Alignment.CenterHorizontally else Alignment.Start,
        ) {
            Text(
                text = title,
                style = titleStyle,
                color = titleColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = subtitleColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }

    val navigationContent: @Composable () -> Unit = {
        if (onBackClick != null) {
            IconButton(
                modifier = Modifier.testTag(TestTags.BACK_BUTTON),
                onClick = onBackClick,
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(id = R.string.action_back),
                    tint = iconColor,
                )
            }
        }
    }

    Column(modifier = modifier) {
        if (centerAligned) {
            CenterAlignedTopAppBar(
                title = titleContent,
                navigationIcon = navigationContent,
                actions = actions,
                colors =
                TopAppBarDefaults.topAppBarColors(
                    containerColor = containerColor,
                    titleContentColor = titleColor,
                ),
            )
        } else {
            TopAppBar(
                title = titleContent,
                navigationIcon = navigationContent,
                actions = actions,
                colors =
                TopAppBarDefaults.topAppBarColors(
                    containerColor = containerColor,
                    titleContentColor = titleColor,
                ),
            )
        }
        if (showDivider) {
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        }
    }
}
