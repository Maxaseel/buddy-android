package com.example

import android.app.Application
import android.content.Context
import com.example.data.local.BayanDatabase
import com.example.data.local.SettingsRepository
import com.example.data.remote.AiTranslationService
import com.example.data.repository.BayanRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/**
 * Holds BayanKeys singletons. Buddy uses BuddyApp as the real Application,
 * so this is initialized from BuddyApp.onCreate() (or lazily from any context).
 */
class BayanApplication private constructor(context: Context) {

    val appContext: Context = context.applicationContext
    val contentResolver get() = appContext.contentResolver
    val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    val database: BayanDatabase by lazy { BayanDatabase.getInstance(context) }
    val settingsRepository: SettingsRepository by lazy { SettingsRepository(context) }
    val bayanRepository: BayanRepository by lazy {
        BayanRepository(database.bayanDao(), settingsRepository)
    }
    val aiTranslationService: AiTranslationService by lazy { AiTranslationService(context.applicationContext) }

    fun ensureSeeded() {
        applicationScope.launch {
            bayanRepository.ensureSeeded()
        }
    }

    companion object {
        @Volatile private var instance: BayanApplication? = null

        fun get(context: Context): BayanApplication {
            return instance ?: synchronized(this) {
                instance ?: BayanApplication(context.applicationContext).also {
                    instance = it
                    it.ensureSeeded()
                }
            }
        }
    }
}
