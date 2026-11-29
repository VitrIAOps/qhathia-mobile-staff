package com.qhathia.mobile.staff.feature.productregister.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.qhathia.mobile.staff.core.ui.theme.Dimens
import com.qhathia.mobile.staff.feature.productregister.R

/** Registration header: a back chevron, the bold screen title and a bell that opens Solicitudes. */
@Composable
internal fun ProductRegisterHeader(
    onBack: () -> Unit,
    onOpenOrderRequests: () -> Unit,
    modifier: Modifier = Modifier,
    /** False while Solicitudes is off (`ORDER_REQUESTS`): no bell. */
    showBell: Boolean,
    bellEnabled: Boolean = true,
    backEnabled: Boolean = true,
    compact: Boolean = false,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = if (compact) 0.dp else Dimens.SpaceSm),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onBack, enabled = backEnabled) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = stringResource(R.string.register_back_cd),
                tint = MaterialTheme.colorScheme.onSurface,
            )
        }
        Text(
            text = stringResource(R.string.register_title),
            // A short window keeps the header to one slim row (S17-07).
            style = if (compact) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = Dimens.SpaceXs),
        )
        // Opens Solicitudes, like the bells on Inicio and Mi perfil.
        if (showBell) IconButton(onClick = onOpenOrderRequests, enabled = bellEnabled) {
            Icon(
                imageVector = Icons.Outlined.Notifications,
                contentDescription = stringResource(R.string.register_bell_cd),
                tint = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}
