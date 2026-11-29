# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.1.1] — versionCode 28

### Added

- **License**: the project is now licensed under the **GPL-3.0** (LICENSE file, verified byte-identical to the official text, + README section).

### Changed

- **Privacy: Android backup disabled** (`allowBackup="false"` + `dataExtractionRules`): the feelings database and preferences no longer participate in Android cloud backup or device-to-device transfer — consistent with the "all data stays on your device" promise.

### Fixed

- **Store descriptions** (en-US, de-DE): updated to the current feature set (four wheels, four languages, stats patterns, summary export, backup) — they still advertised "English and German" and only the Willcox wheel.
- **About label**: the GitHub link in Settings → About no longer says "(placeholder)".
- **CI (screenshots workflow)**: least-privilege permissions (`contents: read`), JDK 21 instead of 17, `bundler-cache: false` (no Gemfile.lock in the repo, Ruby is not installed locally).

## [1.1.0] — versionCode 27

### Added

- **Active wheel on the Wheel screen (level 1)**: the wheel screen now subtly shows the name of the currently selected emotion wheel in the bottom slot (same place and style as the "tap the center to save" hint on levels 2/3), so it is always visible which wheel is in use.

### Changed

- **AGP updated**: 9.5.1 → 9.5.3 (build tooling maintenance).

## [1.0.0] — versionCode 26

### Added

- **Material You dynamic colors**: new theme option "Material You" in Settings that follows the Android 12+ system wallpaper colors (`dynamicLightColorScheme` / `dynamicDarkColorScheme`). On Android < 12 it falls back to the built-in light/dark scheme.
- **Weekday pattern in Stats**: a bar chart showing how many entries were tracked per weekday (Mon–Sun) for the selected timeline.
- **Time-of-day pattern in Stats**: bars showing entries grouped into morning (5–11), afternoon (12–17), evening (18–22) and night.
- **Current wheel in Stats**: the stats screen shows which emotion wheel is currently selected.
- **Summary image export**: new button at the bottom of the Stats screen. It exports the currently selected timeline (7 days / 30 days / 90 days / 1 year / all via the existing chips); the shared PNG starts with a short flowing text summary ("In the last 30 days, 42 feelings were logged. “Happy” was logged most often, followed by “Sad”."), followed by weekday pattern, time-of-day pattern and top-5 emotion charts — e.g. to take along to a therapist visit. Rendered with plain `android.graphics.Canvas` for deterministic output; shared via the existing FileProvider. The entries are actually filtered by the chosen period.

### Changed

- **Stats: removed the "most frequent" text line** — the core emotion bar chart right below shows the same information (including counts), so the line was redundant.

### Fixed

- **Layout on narrow screens / different display densities** (e.g. LineageOS with a different density or font scale than the stock ROM): the timeline filter chips in Stats and Settings now wrap into the next line (`FlowRow`) instead of squeezing the last chip letter-by-letter; the toggle rows in Settings no longer push the switch off-screen — the label wraps next to the switch instead.
- **Wheel in landscape orientation**: the wheel is now sized by the smaller screen constraint (`aspectRatio(1f, matchHeightConstraintsFirst = true)`), so it fits the available height in landscape instead of overflowing and being clipped. The app header compacts in landscape to give the wheel more room.
- **Duplicate feeling translations**: along several drill-down paths the German labels of level 2 and 3 were identical (e.g. Verängstigt–Besorgt–Besorgt, Überrascht–Erstaunt–Erstaunt, Glücklich–Dankbar–Dankbar), making the levels indistinguishable. Now distinct: Worried→Sorgenvoll, Astonished→Sprachlos, Revolted→Ekel, Thankful→Erkenntlich, Disheartened→Niedergeschlagen, Terrified→Panisch (was mistranslated as "terrorisiert"); the Zeiger wheel's level-3 "Unsure" is now "Uncertain" (Zweifelnd) so it no longer collides with level-2 "Insecure" (Unsicher). Same-path duplicates in Spanish and French were fixed as well (Thankful, Disheartened, Sickened, evening, French Apprehensive), and the missing translation for Willcox's "Daring" was added.

### Removed

- **Blob glow effect and its setting**: the glow around the emotion blobs looked artificial rather than hand-crafted, and fundamental design decisions should not be left to the user as a toggle. The blobs are back to the original clean 2dp outline without glow; the "Blob glow" section in Settings is gone.

## [0.8.0] — versionCode 25

### Added

- **Edge-to-edge display**: the app now draws behind system bars (status bar, navigation bar) for a more immersive look (`enableEdgeToEdge()`).
- **Predictive back gesture**: enabled `enableOnBackInvokedCallback` in the manifest so the back gesture in the wheel screen animates smoothly on Android 14+.
- **Batched delete undo in History**: when deleting multiple entries quickly, a single snackbar now shows "X entries deleted" (instead of one snackbar per entry) with a single Undo action that restores all deleted entries at once. Snackbar duration is `Long` (~10s).
- **Batched delete undo in Settings → "Delete all entries"**: the "Delete all" confirmation now shows a snackbar with "X entries deleted" and an Undo action instead of a plain toast.
- **Subtle glow effect on emotion blobs**: each blob now has a soft, Gaussian-blurred halo around its outline using `BlurMaskFilter`. The outline was reduced from 2dp to 1dp for a more refined look.
- **Blob glow toggle**: a new switch in Settings ("Blob glow") to turn the glow on or off. When off, the outline reverts to 2dp with no glow.

### Changed

- **Blob outline**: reduced stroke width from 2dp to 1dp for a finer, more elegant appearance.
- **History snackbar duration**: changed from `Short` (~1.5s) to `Long` (~10s) to give more time for Undo.

### Fixed

- **Duplicate `"wheel"` string key**: the `strings` map in `Strings.kt` had two entries with key `"wheel"` — the second one (Emotion wheel / Gefühlsrad) silently overwrote the first (Wheel / Rad), causing the bottom navigation tab to show "Emotion wheel" instead of "Wheel". Renamed the second key to `"wheel_label"`.
- **File I/O on main thread**: `saveBackupNow()` in `AppViewModel` was writing the backup file with `file.writeText()` on the main thread (via `viewModelScope.launch` which defaults to `Main`). Now wraps the file write in `withContext(Dispatchers.IO)`.
- **Import without conflict strategy**: `FeelingDao.insertAll()` had no `OnConflictStrategy`, which could create duplicate entries on re-import. Added `OnConflictStrategy.REPLACE`.

### Updated (dependencies & build config)

- `compileSdk`: 34 → 37
- `targetSdk`: 34 → 36
- `compose-bom`: 2024.06.00 → 2026.09.00
- `core-ktx`: 1.13.1 → 1.19.1
- `activity-compose`: 1.9.0 → 1.13.0
- `lifecycle-*`: 2.8.3 → 2.11.0
- `navigation-compose`: 2.7.7 → 2.10.2
- **Release build**: `isMinifyEnabled` now `true` + `isShrinkResources = true` (previously disabled, so ProGuard/R8 rules and resource shrinking were not applied to release builds).

---

## [0.7.0] — versionCode 19

The emotion wheel is now selectable in Settings — included: "Infeel Wheel (Willcox + Unsure)", "Feeling Wheel" by Gloria Willcox (1982), "Feelings Wheel" by Kalen Zeiger (2026, psychology.com) and "Open Emotion Wheel" by David Thorpe (2025, openemotionwheel.com). A custom editable wheel can be added in Emotions.kt.

## [0.6.7] — versionCode 18

Hotfix: tapping a level-2 emotion that has no level-3 children (e.g. "Embarrassed" under "Unsure") now saves directly instead of switching to an empty level 3.

## [0.6.6] — versionCode 17

Hotfix: the "Out of control" blob (Bad > Stressed) now bulges slightly to the right.

## [0.6.5] — versionCode 16

Hotfix: core emotion blobs on the wheel are back to their original size (less overlap); only level 2/3 blobs keep the rounder, larger shape so long labels fit inside.

## [0.6.4] — versionCode 15

Hotfix: wheel ring distance back to the original spacing; blobs keep the rounder shape so long labels still fit inside.

## [0.6.3] — versionCode 14

Hotfix: history rows show the emotion's face icon instead of a plain color dot; delete button uses a trash icon; the delete snackbar names the emotion ("Entry <emotion> deleted"). Wheel blobs sit further out from level 2 on and are rounder, so long labels like "Out of control" fit fully inside the blob.

## [0.6.2] — versionCode 13

Hotfix: snackbars now always auto-dismiss after the short duration (4 s).

## [0.6.1] — versionCode 12

Hotfix: in the note dialog heading the emotion is now lowercase ("Why are you happy?").

## [0.6.0] — versionCode 11

The note dialog now asks about the chosen feeling directly — "Why are you <emotion>?" when saving, "Why were you <emotion>?" when editing an entry in the history.

## [0.5.1] — versionCode 10

Hotfix: the info (i) badges now sit on the emotion blobs instead of floating in the corner next to them.

## [0.5.0] — versionCode 9

New info hints on the feeling wheel — tap the (i) badge on any emotion for a short description. Can be turned off in Settings under "Emotion hints".

## [0.4.4] — versionCode 8

Rebrand to Infeel. Settings buttons cleaned up; "Clear history" is now clearly marked as a destructive action. Emotion blobs on the wheel give clearer feedback when tapped.

## [0.4.3] — versionCode 7

Hotfix: settings reordered — theme and language first, then export & share, then backup.

## [0.4.2] — versionCode 6

Hotfix: slightly larger blobs on crowded rings (Angry, Happy) so they are easier to tap.

## [0.4.1] — versionCode 5

Hotfix: clearer backup button label ("Choose save location") and removed the redundant hint text.

## [0.4.0] — versionCode 4

Spanish and French translations added. Smaller blobs on crowded rings (Angry, Happy) to avoid overlap. Line break in the German label of "Let down".

## [0.2.0] — versionCode 2

New: notes/reasons for entries (add via snackbar action or tap an entry in history). Undo when deleting entries. Stats: daily trend chart and top sub-emotions.

## [0.1.0] — versionCode 1

Initial release of Infeel — a private feelings wheel for Android.
