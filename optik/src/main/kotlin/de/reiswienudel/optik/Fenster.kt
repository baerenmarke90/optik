package de.reiswienudel.optik

import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

/** Fragt nach, bevor etwas passiert. [destructive] färbt [confirm] rot, `null` bei [dismiss] lässt den zweiten Knopf weg. */
@Composable
fun AskDialog(
    title: String,
    text: String?,
    confirm: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    destructive: Boolean = false,
    dismiss: String? = stringResource(android.R.string.cancel),
) = AlertDialog(
    onDismiss,
    { DialogButton(confirm, if (destructive) Optik.colors.destructive else Optik.colors.accent, onConfirm) },
    modifier,
    dismissButton = { if (dismiss != null) DialogButton(dismiss, Optik.colors.accent, onDismiss) },
    title = { Text(title, color = Optik.colors.label, style = OptikType.navTitle) },
    text = if (text == null) null else ({ Text(text, Modifier.verticalScroll(rememberScrollState()), Optik.colors.secondaryLabel, style = OptikType.subhead) }),
)

@Composable
private fun DialogButton(label: String, color: Color, onClick: () -> Unit) = TextButton(onClick) { Text(label, color = color, style = OptikType.button) }

/** Meldungen von Material, nur heller und runder. Bei großer Schrift steht der Knopf unter dem Text. Gehört in `snackbarHost` eines Scaffold. */
@Composable
fun MessageHost(state: SnackbarHostState, modifier: Modifier = Modifier) = SnackbarHost(state, modifier) {
    Snackbar(
        // Material lässt unten 12 dp frei, hier sind es 4.
        it, Modifier.offset(y = 8.dp), LocalDensity.current.fontScale >= 1.3f, shape = RoundedCornerShape(OptikSize.messageCorner), containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        contentColor = Optik.colors.label, actionColor = Optik.colors.accent, dismissActionContentColor = Optik.colors.secondaryLabel,
    )
}
