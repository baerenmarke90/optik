# Optik

Eine kleine Optik für Android-Apps mit Jetpack Compose und Material 3: Farben, Schriftstufen, Abstände und eine Handvoll dünner Bausteine.

Die Dateien hier werden erzeugt und als Ganzes ersetzt. Änderungen bitte nicht von Hand, Beiträge werden nicht übernommen.

## Einbinden

Als Git-Untermodul `optik/` in der App, dazu in `settings.gradle.kts`:

```kotlin
include(":optik")
project(":optik").projectDir = file("optik/optik")
```

In `app/build.gradle.kts`: `implementation(project(":optik"))`. Die App braucht in ihrer `libs.versions.toml` die Namen `compose-bom`, `compose-ui`, `compose-foundation` und `compose-material3`, Material ab 1.5.0. Gebaut mit Android Gradle Plugin 9.5, `compileSdk` 37.1 und `minSdk` 29.

```kotlin
OptikTheme {
    Page("Einstellungen", onBack = { }) {
        SectionHeader("Allgemein")
        Group(
            { SwitchRow("Ton", ton, { ton = it }, icon = O.drawable.lucide_volume_2) },
            { RowItem("Lizenzen", icon = O.drawable.lucide_scale) { } },
        )
    }
}
```

`O` steht für `import de.reiswienudel.optik.R as O`.

| Datei | Inhalt |
|---|---|
| `Thema.kt`, `Werte.kt` | `OptikTheme`, `optikScheme` (ohne Compose), `ThemeMode`, `Optik.colors`, `OptikType`, `OptikSize`, `OptikMotion` |
| `Zeilen.kt` | `SectionHeader`, `Note`, `Group`, `GroupSegment`, `RowItem`, `SwitchRow`, `SelectRow` |
| `Seite.kt` | `TopBar`, `Page`, `PageWidth`, `EmptyState` |
| `Fenster.kt` | `AskDialog`, `MessageHost` |
| `Seitenwechsel.kt` | `PageMotion` für die Übergänge von `NavHost`. Bei der Zurück-Geste `popEnter` für `predictivePopEnterTransition` und `gestureExit` für `predictivePopExitTransition` |
| `Symbol.kt`, `Person.kt` | `Ico`, `IcoButton`, `personColor`, `personInitials` |

Untere Leiste, „+“-Knopf, Blätter, Suche und Zeitwahl kommen direkt aus Material 3. Mit `OptikTheme` haben sie die passenden Farben.

## Lizenz

Copyright 2026 Reis wie Nudel. GNU General Public License, nur Version 3 (GPL-3.0-only), siehe [LICENSE](LICENSE). Ohne Gewährleistung.
Die Symbole stammen aus Lucide (ISC), einige davon aus Feather (MIT), siehe [LICENSE-LUCIDE.txt](LICENSE-LUCIDE.txt).

Namen und App-Symbole der Apps von Reis wie Nudel gehören nicht dazu und sind nicht freigegeben.
