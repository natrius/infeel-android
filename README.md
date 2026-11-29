# Infeel (Android)

A native Android app for tracking feelings, built with **Kotlin + Jetpack Compose**. It's built to expand your own emotional vocabulary.

The feeling vocabulary follows published feelings wheels, like https://psychology.com/tools/feelings-wheel for the original wheel, and
https://juntoemotionwheel.com/learn/history-of-the-emotion-wheel for the history of emotion wheels (Junto also has its own variant of the wheel). 
Four wheels are selectable in Settings: the Infeel wheel (basically Willcox' wheel plus Unsure - sometimes you simply aren't sure what you feel), 
the original Feeling Wheel by Gloria Willcox (1982), the Feelings Wheel by Kalen Zeiger (2026) and the Open Emotion Wheel by David Thorpe (2025).

## Features

- **Wheel with 3 levels** (four wheels to choose from in Settings):
  - Level 1: core emotions around the center (Happy, Sad, Angry, …)
  - Tap a blob → level 2: core emotion sits in the middle, sub emotions around it
  - Tap a sub emotion → level 3: sub emotion in the middle, specific feelings around it
  - **Tap the center at any level to confirm & save**; tapping an outer feeling of
    level 3 saves the full path (core › sub › specific)
- **Notes / reasons**: add a note to an entry via the snackbar action after saving, or by tapping an entry in the history; notes are included in all exports
- **History**: all tracked feelings, newest first, grouped by day, notes shown inline, tap to edit the note, delete with **batched undo** (quick successive deletions share one snackbar with a single undo)
- **Stats**: selectable timeline (7/30/90/365 days or all, default 30), daily trend line, counts per core emotion as colored bars, top sub-emotions, weekday and time-of-day patterns, currently selected wheel
- **Summary image export** (Stats): shareable PNG of the selected period — a short text summary (period, entry count, most frequent emotions) plus weekday, time-of-day and top-emotion charts, e.g. to take along to a therapist visit
- **Backup**: automatic (never / every app open / weekly / monthly) into the app folder, manual „backup now", save to a chosen location, restore from JSON; shows the last backup time
- **Export & share**: CSV (spreadsheets), JSON, plain text via the system share sheet
- **Theme**: light/dark/system (default: follow system) or Material You dynamic colors (Android 12+)
- **Language**: English, German, Spanish, French; follows system by default; easily extendable (see below)

## Using the wheel - a 60-second practice

Based on The Junto Institute's guide 'How to use an emotion wheel' (Raman Chadha)

1. Check in with yourself. Pause for a few breaths and notice how your body feels before reaching for a label.
2. Choose a core emotion. Ask "how am I feeling right now?" and pick the right *family* (here: one of the core blobs) - 
    a rough fit is enough. 
3. Choose the next emotion or feeling. Drill from level 2 into level 3 until one word "clicks" - the one that makes you recognise yourself. 
    If none fits, go back up a level. (The (i) badge on each blob shows a short description if words feel too similar.)
4. Name it. Say or write the word: putting feelings into words ("affect labelling") measurably calms the brain's alarm response. 
    In Infeel this is the tap that saves the entry.
5. Notice what prompted it. Jot down the trigger - Infeel's note dialog asks "Why are you …?" 
    You don't have to note something down, but it could help see a pattern later on.

Habit tips: keep it to about sixty seconds, don't grade yourself, and trust the record - patterns become visible over weeks, not days. 
If a feeling isn't on the wheel, take the closest word and note your own term. 
**And if you are in acute distress, the wheel is no substitute for professional help.**

## Build & run

1. Install **Android Studio** (a current version; bundles a suitable JDK).
2. Open this folder as a project. Gradle and all dependencies
   (AGP 9.x, Kotlin 2.x, Compose, Room) are downloaded automatically
   via `gradle/wrapper/gradle-wrapper.properties`.
3. Let Gradle sync finish, then press **Run** with a device/emulator attached (minSdk 26 / Android 8.0+).

Command line:

```bash
./gradlew assembleDebug       # APK: app/build/outputs/apk/debug/app-debug.apk
./gradlew installDebug        # install on connected device
```

For a signed, distributable release APK run `sign-release.ps1` (PowerShell;
needs a keystore — see the script header for one-time setup).

## Planned features (not yet implemented)

- **Daily reminder**: notification „How do you feel?" at a configurable time (needs `POST_NOTIFICATIONS` permission + AlarmManager/WorkManager)
- **App lock**: PIN or biometric lock (BiometricPrompt) to protect the history
- History search/filter, editing an entry's emotion, calendar view
- Stats: level-2/3 breakdown charts
- Home screen widget (Glance), PDF export

## Notes

- Feeling vocabulary: the exact mappings were assembled from each wheel's vocabulary and can be adjusted in `Emotions.kt` without touching any other code.
- **Emotion descriptions (info hints)**: the short texts behind the (i) badges on the wheel are hand-written and can sometimes be imprecise or not quite fitting.
  They live in `Strings.kt` (the `desc_*` entries) and can be refined at any time.
  Known limitation: **level-3 feelings have no descriptions of their own yet** - the info dialog falls back to the level-2 parent's text 
  (`td(name, parent)` in `Strings.kt`). Adding a `desc_<name>` entry for a level-3 word overrides the fallback.
- The blob shapes are generated deterministically (`seedFor(name)`), so every feeling word keeps a stable, organic shape across sessions.
- All data stays on the device (Room DB `feels.db`); no network permission is requested.
- Originally created by Dr. Gloria Willcox - the Feelings Wheel, Transactional Analysis Journal 12:4 (1982).

## License

This project is licensed under the **GNU General Public License v3.0** — see [LICENSE](LICENSE). You may use, study, share and improve it; derivatives must be published under the same license. The feeling vocabulary follows published wheels by their respective authors (see above).
