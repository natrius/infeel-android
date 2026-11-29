# Fastlane Setup for Infeel

This directory contains the Fastlane configuration for the Infeel Android app.

## Lanes

### `screenshots`
Captures screenshots for F-Droid and Google Play metadata.

```bash
# Requires a connected device or running emulator
bundle exec fastlane screenshots
```

Screenshots are saved to `fastlane/metadata/android/<locale>/images/phoneScreenshots/`.

### `fdroid`
Builds a release APK and prepares F-Droid metadata.

```bash
bundle exec fastlane fdroid
```

For debug-signed builds (no keystore needed), leave the keystore env vars empty.

### `bump_version`
Increments the versionCode and sets a new versionName in `build.gradle.kts`.

```bash
bundle exec fastlane bump_version version_name:0.2.0
```

### `play_store`
Scaffolded for Google Play deployment. Not yet active — requires a service account JSON key.
See the commented-out `supply` action in `Fastfile`.

## F-Droid Submission

F-Droid reads the Fastlane metadata structure from `fastlane/metadata/android/` in your repository.
To submit the app to F-Droid:

1. Create a merge request at https://gitlab.com/fdroid/fdroiddata
2. Add a build recipe (YAML file) for Infeel
3. The metadata in `fastlane/metadata/android/` will be picked up automatically

See: https://f-droid.org/docs/All_About_Descriptions_Graphics_and_Screenshots/

## Metadata Structure

```
fastlane/metadata/android/
├── en-US/
│   ├── title.txt              (app name, max 50 chars)
│   ├── short_description.txt  (max 80 chars, required)
│   ├── full_description.txt   (max 4000 chars, required)
│   ├── changelogs/
│   │   └── 1.txt              (changelog for versionCode 1, max 500 chars)
│   └── images/
│       └── phoneScreenshots/  (populated by screengrab)
└── de-DE/
    ├── title.txt
    ├── short_description.txt
    ├── full_description.txt
    ├── changelogs/
    │   └── 1.txt
    └── images/
        └── phoneScreenshots/
```

## CI/CD

GitHub Actions workflows are in `.github/workflows/`:

- `screenshots.yml` — manually triggered, captures screenshots on an emulator
- `release.yml` — triggered on `v*` tags, builds release APK, creates GitHub Release

## First-time Setup

```bash
# Install Ruby dependencies
bundle install

# Verify fastlane is working
bundle exec fastlane --version
```
