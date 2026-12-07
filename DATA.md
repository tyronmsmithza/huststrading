# Updating the content

Everything that changes lives in `www/data.json`: `market`, `duals`, `movers`, `desk` notes, `plans` (week, month, quarter) and `brief` (the Morning Briefing HTML).
Commit a new `data.json` to `main` and the app picks it up next time it opens (or when you tap the refresh arrow). No APK build is triggered by a data-only change.
