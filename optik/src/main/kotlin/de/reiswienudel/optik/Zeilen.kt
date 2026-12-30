package de.reiswienudel.optik

import androidx.annotation.DrawableRes
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

/** Benennt die Gruppe darunter. */
@Composable
fun SectionHeader(text: String, modifier: Modifier = Modifier) =
    Text(text, modifier.padding(horizontal = 28.dp).padding(top = 20.dp, bottom = 8.dp).semantics { heading() }, Optik.colors.accent, style = OptikType.sectionHeader)

/** Kleiner Text, der eine Gruppe erklärt. */
@Composable
fun Note(text: String, modifier: Modifier = Modifier) =
    Text(text, modifier.padding(horizontal = 28.dp, vertical = 12.dp), Optik.colors.secondaryLabel, style = OptikType.subhead)

/** Stapelt Zeilen mit schmaler Fuge. `null` überspringen wir, so lässt sich eine Zeile mit `if` weglassen. */
@Composable
fun Group(vararg rows: (@Composable () -> Unit)?, modifier: Modifier = Modifier, color: Color = Optik.colors.cell) {
    val shown = rows.filterNotNull()
    Column(modifier.padding(horizontal = OptikSize.inset), Arrangement.spacedBy(OptikSize.gap)) {
        shown.forEachIndexed { index, row -> GroupSegment(index, shown.size, color = color, content = row) }
    }
}

/** Hintergrund einer Zeile, nur am Anfang und Ende der Gruppe mit großen Ecken. Direkt nur in einer `LazyColumn` nötig. */
@Composable
fun GroupSegment(index: Int, count: Int, modifier: Modifier = Modifier, color: Color = Optik.colors.cell, content: @Composable () -> Unit) {
    val outer = CornerSize(OptikSize.cornerOuter)
    var shape = RoundedCornerShape(OptikSize.cornerInner)
    if (index == 0) shape = shape.copy(topStart = outer, topEnd = outer)
    if (index + 1 == count) shape = shape.copy(bottomStart = outer, bottomEnd = outer)
    Surface(modifier.fillMaxWidth(), shape, color, content = content)
}

/** Eine Zeile. [lead] ersetzt das Symbol, etwa durch ein Bild, [trail] steht am rechten Rand. Ohne [onClick] ist sie nur Text. */
@Composable
fun RowItem(
    title: String,
    sub: String? = null,
    @DrawableRes icon: Int? = null,
    modifier: Modifier = Modifier,
    iconTint: Color = Optik.colors.accent,
    titleColor: Color = Optik.colors.label,
    subColor: Color = Optik.colors.secondaryLabel,
    subLines: Int = Int.MAX_VALUE,
    lead: (@Composable () -> Unit)? = null,
    trail: (@Composable () -> Unit)? = null,
    enabled: Boolean = true,
    onLongClick: (() -> Unit)? = null,
    onClick: (() -> Unit)? = null,
) = Row(
    modifier.fillMaxWidth().heightIn(min = OptikSize.rowHeight)
        .then(if (onClick == null) Modifier else Modifier.combinedClickable(enabled, role = Role.Button, onLongClick = onLongClick, onClick = onClick))
        .padding(horizontal = 16.dp, vertical = 8.dp),
    Arrangement.spacedBy(OptikSize.iconGap), Alignment.CenterVertically,
) {
    if (lead != null) lead() else if (icon != null) Ico(icon, tint = iconTint.faded(!enabled))
    Column(Modifier.weight(1f)) {
        Text(title, color = titleColor.faded(!enabled), style = OptikType.body)
        if (!sub.isNullOrEmpty()) Text(sub, color = subColor.faded(!enabled), style = OptikType.subhead, maxLines = subLines, overflow = TextOverflow.Ellipsis)
    }
    trail?.invoke()
}

/** An oder aus. Tippen geht überall, nicht nur auf dem Schalter. */
@Composable
fun SwitchRow(
    title: String,
    checked: Boolean,
    onChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    sub: String? = null,
    @DrawableRes icon: Int? = null,
    enabled: Boolean = true,
) = RowItem(
    title, sub, icon, modifier.toggleable(checked, enabled = enabled, role = Role.Switch, onValueChange = onChange), enabled = enabled,
    trail = { Switch(checked, null, enabled = enabled) },
)

/** Eins aus [options]. In der Zeile steht nur [selected], die übrigen klappen beim Tippen auf. */
@Composable
fun <T> SelectRow(
    title: String,
    options: List<T>,
    selected: T,
    label: @Composable (T) -> String,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier,
    @DrawableRes icon: Int? = null,
    enabled: Boolean = true,
) = Box(modifier) {
    var open by rememberSaveable { mutableStateOf(false) }
    val arrow = Optik.colors.secondaryLabel.faded(!enabled)
    RowItem(title, label(selected), icon, enabled = enabled, trail = { Ico(R.drawable.lucide_chevron_down, tint = arrow, size = 20.dp) }) { open = true }
    DropdownMenu(open, { open = false }, shape = RoundedCornerShape(OptikSize.fieldCorner), containerColor = MaterialTheme.colorScheme.surfaceContainerHighest) {
        options.forEach { option ->
            DropdownMenuItem(
                { Text(label(option), style = OptikType.body) },
                { open = false; if (option != selected) onSelect(option) },
                Modifier.semantics { this.selected = option == selected },
                trailingIcon = if (option == selected) ({ Ico(R.drawable.lucide_check, size = 20.dp) }) else null,
            )
        }
    }
}
