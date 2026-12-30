package de.reiswienudel.optik

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally

/**
 * Seiten schieben sich von rechts herein und dorthin wieder hinaus. Für `NavHost`, jeden Übergang einzeln einsetzen.
 * Bei der Zurück-Geste [popEnter] für `predictivePopEnterTransition` und [gestureExit] für `predictivePopExitTransition`, sonst schrumpft die Seite.
 */
object PageMotion {
    val enter: EnterTransition = slideInHorizontally(tween(OptikMotion.page)) { it }

    /** Die alte Seite wartet unter der neuen. Mit `None` wäre sie sofort weg. */
    val exit: ExitTransition = fadeOut(tween(OptikMotion.page), targetAlpha = 0.99f)
    val popEnter: EnterTransition = EnterTransition.None
    val popExit: ExitTransition = slideOutHorizontally(tween(OptikMotion.page)) { it }

    /** Halb gewischt heißt halb draußen. Mit der Kurve von [popExit] eilt die Seite der Hand davon. */
    val gestureExit: ExitTransition = slideOutHorizontally(tween(OptikMotion.page, easing = LinearEasing)) { it }
}
