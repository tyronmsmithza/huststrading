# Hust Desk

Hust Capital trading desk as a real Android app: Today, Week, Month, Quarter, Ideas and Briefing tabs, with Print buttons.
Built with Capacitor, the same setup as the fixtures app.

- Install: open the latest Actions run, download the `huststrading-apk` artifact, unzip it, install the APK. Each build installs over the previous one (fixed signing key, versionCode = run number).
- Content: on launch the app downloads `www/data.json` from raw.githubusercontent.com. If that fails it uses the last downloaded copy, then the copy bundled in the APK. Updating `www/data.json` never needs a new APK.
- Note: the raw download only works while this repo is public.
