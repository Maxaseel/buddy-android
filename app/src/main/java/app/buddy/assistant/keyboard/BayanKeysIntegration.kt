package app.buddy.assistant.keyboard

/**
 * Stage 1 integration marker for BayanKeys keyboard merge.
 *
 * Planned next steps:
 * - Register an InputMethodService (BayanKeys IME) in AndroidManifest.
 * - Port BayanKeys ime/ + ui theme/data modules into this package.
 * - Add a Buddy settings entry to enable/configure the keyboard.
 * - Add a separate "keyboard AI provider" option backed by Buddy connections.
 */
object BayanKeysIntegration {
    const val STAGE = "1-foundation-kotlin-compose-enabled"
}
