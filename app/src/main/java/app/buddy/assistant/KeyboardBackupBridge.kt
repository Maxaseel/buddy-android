package app.buddy.assistant

import android.content.Context
import com.example.BayanApplication
import kotlinx.coroutines.runBlocking

/**
 * Bridge so Buddy's Java Backup can include/restore the keyboard's data (learned words,
 * pinned clipboard + order, passwords, and full keyboard settings/theme/API keys) in the
 * same backup file.
 */
object KeyboardBackupBridge {
    @JvmStatic
    fun exportJson(context: Context): String {
        val app = BayanApplication.get(context.applicationContext)
        return runBlocking { app.bayanRepository.exportBackup() }
    }

    @JvmStatic
    fun importJson(context: Context, rawJson: String): Int {
        val app = BayanApplication.get(context.applicationContext)
        return runBlocking {
            app.bayanRepository.importBackup(rawJson).getOrThrow()
        }
    }
}
