package de.reiswienudel.optik

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Kopfzeile von Material mit unserem Pfeil: links Zurück ([onBack]), darunter auf Wunsch [sub], rechts [actions]. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    title: String,
    modifier: Modifier = Modifier,
    sub: String? = null,
    onBack: (() -> Unit)? = null,
    lead: @Composable () -> Unit = {},
    scroll: TopAppBarScrollBehavior? = null,
    actions: @Composable RowScope.() -> Unit = {},
) = TopAppBar(
    title = {
        Column(Modifier.padding(start = if (onBack == null) 0.dp else 4.dp)) {
            Text(title, Modifier.semantics { heading() }, Optik.colors.label, style = OptikType.navTitle, maxLines = 1, overflow = TextOverflow.Ellipsis)
            if (sub != null) Text(sub, color = Optik.colors.secondaryLabel, style = OptikType.footnote, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    },
    modifier = modifier,
    navigationIcon = { if (onBack != null) IcoButton(R.drawable.lucide_arrow_left, stringResource(R.string.optik_back), onClick = onBack) else lead() },
    actions = actions,
    colors = TopAppBarDefaults.topAppBarColors(Optik.colors.groupedBackground, Optik.colors.groupedBackground),
    scrollBehavior = scroll,
)

/** Breiter wird der Inhalt einer Seite nicht, auch nicht auf Tablets. */
val PageWidth = 640.dp

/** Eine Seite mit Kopfzeile, die beim Lesen Platz macht. [bottom] scrollt nicht mit und bleibt auch beim Tippen sichtbar. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Page(
    title: String,
    onBack: (() -> Unit)?,
    modifier: Modifier = Modifier,
    actions: @Composable RowScope.() -> Unit = {},
    bottom: (@Composable () -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val list = rememberScrollState()
    val bar = rememberTopAppBarState()
    // Ist die Kopfzeile weg, passt der Inhalt manchmal gerade so hin. Sie muss sich trotzdem zurückholen lassen.
    val header = TopAppBarDefaults.enterAlwaysScrollBehavior(list, bar, canScroll = { bar.collapsedFraction > 0f || list.maxValue > 0 })
    Scaffold(
        modifier.imePadding().nestedScroll(header.nestedScrollConnection),
        topBar = { TopBar(title, onBack = onBack, scroll = header, actions = actions) },
        bottomBar = { if (bottom != null) Box(Modifier.navigationBarsPadding()) { bottom() } },
        containerColor = Optik.colors.groupedBackground,
        contentWindowInsets = WindowInsets.safeDrawing,
    ) { edges ->
        Column(Modifier.fillMaxSize().verticalScroll(list).padding(edges), horizontalAlignment = Alignment.CenterHorizontally) {
            Column(Modifier.widthIn(max = PageWidth).fillMaxWidth().padding(bottom = 24.dp), content = content)
        }
    }
}

/** Für Seiten ohne Inhalt: großes [icon], darunter [title] und [text], auf Wunsch ein Knopf als [action]. */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun EmptyState(@DrawableRes icon: Int, title: String, modifier: Modifier = Modifier, text: String? = null, top: Dp = 96.dp, action: @Composable () -> Unit = {}) = Column(
    modifier.fillMaxWidth().padding(top = top, bottom = 24.dp).padding(horizontal = 40.dp), Arrangement.spacedBy(8.dp), Alignment.CenterHorizontally,
) {
    Box(Modifier.padding(bottom = 12.dp).size(96.dp).background(Optik.colors.tonal, MaterialShapes.Cookie9Sided.toShape()), Alignment.Center) {
        Ico(icon, tint = Optik.colors.onTonal, size = 42.dp)
    }
    Text(title, Modifier.semantics { heading() }, Optik.colors.label, style = OptikType.navTitle, textAlign = TextAlign.Center)
    if (text != null) Text(text, color = Optik.colors.secondaryLabel, style = OptikType.subhead, textAlign = TextAlign.Center)
    action()
}
