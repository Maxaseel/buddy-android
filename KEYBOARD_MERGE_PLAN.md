# BayanKeys → Buddy merge plan (stage 1 started)

## Stage 1 (done in workspace)
- Cloned `buddy-android` (base) and `bayankeys` (reference).
- Enabled Kotlin + Compose plugin wiring in Buddy Gradle files.
- Added minimal Compose dependencies and a `keyboard/` package placeholder.

## Stage 2 (next)
- Add an `InputMethodService` entry point for Bayan keyboard in `AndroidManifest.xml`.
- Port BayanKeys `ime/` core (layouts, key handling, suggestion bar) into `app.buddy.assistant.keyboard`.
- Keep IME feature isolated from Buddy chat/agent logic.

## Stage 3
- Port themes, clipboard, dictionary, backup, password manager, voice dictation screens/features.
- Add Buddy settings screen entry: enable keyboard + open system IME settings.

## Stage 4 (requested)
- Add "Keyboard AI provider" setting separate from chat provider:
  - same as chat / custom / off.
  - per-task option: proofread, rewrite, translate, keyboard chat.
- Reuse Buddy connections (API keys/local servers/on-device model) via a lightweight direct-text request path (not agent automation sessions).

## Notes / risks
- Buddy is Java/AGP 9.4.1; BayanKeys is Kotlin/Compose (AGP 9.1.x) — version alignment needed.
- Min SDK differs (Buddy 30, BayanKeys 24); merged IME must target Buddy min/target.
- `build.sh` currently compiles Java only (`javac`); Kotlin/Compose build path must be moved to Gradle (or build.sh extended).
- Keep licenses/notices for BayanKeys assets (CLDR/third-party notices).
