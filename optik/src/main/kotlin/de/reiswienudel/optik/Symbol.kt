package de.reiswienudel.optik

import androidx.annotation.DrawableRes
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp

/** Zeichnet ein Symbol in [tint]. [label] nur, wenn es allein etwas sagt und kein Text daneben steht. */
@Composable
fun Ico(@DrawableRes id: Int, modifier: Modifier = Modifier, tint: Color = Optik.colors.accent, size: Dp = OptikSize.icon, label: String? = null) {
    Icon(painter = painterResource(id), contentDescription = label, modifier = modifier.size(size), tint = tint)
}

/** Knopf nur aus einem Symbol. Vorgelesen wird [label], also „Suchen“ statt „Lupe“. */
@Composable
fun IcoButton(@DrawableRes id: Int, label: String, modifier: Modifier = Modifier, tint: Color = Optik.colors.label, enabled: Boolean = true, onClick: () -> Unit) =
    IconButton(onClick, modifier.size(OptikSize.touch), enabled) { Ico(id, tint = tint.faded(!enabled), label = label) }

internal fun Color.faded(yes: Boolean) = if (yes) copy(alpha = 0.38f) else this
