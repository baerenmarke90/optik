package de.reiswienudel.optik

import androidx.compose.ui.graphics.Color

/** Ein Farbpaar für den Kreis einer Person ohne Foto. */
class PersonColor(val fill: Color, val text: Color)

/** Derselbe Name bekommt immer dieselbe Farbe, auch in anderer Schreibweise wie „ANNA“. */
fun personColor(name: String, dark: Boolean): PersonColor =
    (if (dark) PersonColors.dark else PersonColors.light).let { it[name.trim().lowercase().hashCode().mod(it.size)] }

/** Höchstens zwei Zeichen, vom ersten und vom letzten Wort. Telefonnummern zeigen eins. Bleibt nichts übrig, steht „?“ da. */
fun personInitials(name: String): String {
    val signs = name.split(' ', '\u00A0').mapNotNull(::firstSign)
    val head = signs.firstOrNull() ?: return "?"
    val single = signs.size == 1 || Character.isDigit(head.codePointAt(0))
    return (if (single) head else head + signs.last()).uppercase()
}

/** Überspringt Klammern, Bilder und Ähnliches. Ein Zeichen kann aus zwei `Char` bestehen. */
private fun firstSign(word: String): String? {
    var at = 0
    while (at < word.length) {
        val end = word.offsetByCodePoints(at, 1)
        if (Character.isLetterOrDigit(word.codePointAt(at))) return word.substring(at, end)
        at = end
    }
    return null
}
