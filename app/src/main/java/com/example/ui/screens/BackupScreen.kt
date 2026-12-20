package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material.icons.rounded.CloudUpload
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ui.AppStrings.pick
import com.example.ui.components.common.BayanCard
import com.example.ui.components.common.BayanPrimaryButton
import com.example.ui.theme.BayanDimens
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun BackupScreen(
    isAr: Boolean,
    onExportBackup: suspend () -> String = { "" },
    onImportBackup: suspend (String) -> Result<Int> = { Result.success(0) },
    modifier: Modifier = Modifier
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val scope = rememberCoroutineScope()
    var message by remember { mutableStateOf<String?>(null) }
    var busy by remember { mutableStateOf(false) }

    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        if (uri != null) scope.launch {
            busy = true
            message = pick(isAr, "جارٍ الاستعادة...", "Restoring...")
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    val all = app.buddy.assistant.BackupBridge.restore(context, uri)
                    all
                }
            }
            busy = false
            message = result.fold(
                onSuccess = { all ->
                    val base = if (all) {
                        pick(isAr, "تمت الاستعادة. سيُعاد تشغيل Buddy لتطبيقها.", "Restored. Buddy will restart to apply it.")
                    } else {
                        pick(isAr, "تمت الاستعادة (بدون ملفات Linux؛ ثبّت Linux ثم أعد الاستعادة). سيُعاد تشغيل Buddy.", "Restored (without Linux files; install Linux then restore again). Buddy will restart.")
                    }
                    base
                },
                onFailure = {
                    pick(isAr, "تعذرت الاستعادة: ملف غير صالح أو حدث خطأ.", "Could not restore: invalid file or an error occurred.")
                }
            )
            if (result.isSuccess) {
                // Restart so restored prefs/chats are read fresh (same as BackupActivity).
                android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
                    app.buddy.assistant.BackupBridge.restart(context)
                }, 2500)
            }
        }
    }

    Column(
        modifier = modifier.fillMaxSize().padding(BayanDimens.spacingMd),
        verticalArrangement = Arrangement.spacedBy(BayanDimens.spacingMd)
    ) {
        BayanCard {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(BayanDimens.spacingSm)
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.size(BayanDimens.iconTileLarge)
                ) {
                    androidx.compose.foundation.layout.Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.Rounded.CloudUpload,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
                Text(pick(isAr, "النسخ الاحتياطي والاستعادة", "Backup and restore"), style = MaterialTheme.typography.titleLarge)
            }
            Text(
                pick(
                    isAr,
                    "نسخة واحدة تحفظ كل شيء: محادثاتك وإعدادات Buddy وقواعدك وصورك ومهاراتك ومشاريع الوكلاء وما يحتفظون به من كل محادثة، ومعها بيانات لوحة المفاتيح (كلمات المرور والنصوص المثبتة وترتيبها والكلمات المتعلمة والتخصيص الكامل بما في ذلك الثيم وحجم الأيقونات وأزرار الشريط ومفاتيح API) في ملف واحد داخل Downloads/Buddy. استعده هنا أو على هاتف آخر.",
                    "One backup saves everything: your Buddy chats, settings, rules, pictures, skills, agent projects and what they keep from each conversation, plus keyboard data (passwords, pinned clipboard text and order, learned words, and full keyboard customization including theme, icon size, toolbar buttons, and API keys) in a single file inside Downloads/Buddy. Restore it here or on another phone."
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        BayanPrimaryButton(
            text = if (busy) pick(isAr, "جارٍ العمل...", "Working...") else pick(isAr, "تصدير نسخة احتياطية", "Export backup"),
            onClick = {
                if (busy) return@BayanPrimaryButton
                scope.launch {
                    busy = true
                    message = pick(isAr, "جارٍ إنشاء النسخة الاحتياطية...", "Creating backup...")
                    val result = withContext(Dispatchers.IO) {
                        runCatching { app.buddy.assistant.BackupBridge.create(context) }
                    }
                    busy = false
                    message = result.fold(
                        onSuccess = { name -> pick(isAr, "تم حفظ النسخة في Downloads/Buddy: $name", "Saved to Downloads/Buddy: $name") },
                        onFailure = { pick(isAr, "تعذر تصدير النسخة الاحتياطية", "Could not export backup") }
                    )
                }
            },
            icon = Icons.Rounded.CloudUpload,
            modifier = Modifier.fillMaxWidth()
        )
        BayanPrimaryButton(
            text = pick(isAr, "استعادة نسخة احتياطية", "Restore backup"),
            onClick = { if (!busy) importLauncher.launch(arrayOf("application/zip", "application/octet-stream", "*/*")) },
            icon = Icons.Rounded.CloudDownload,
            modifier = Modifier.fillMaxWidth()
        )

        message?.let {
            Text(it, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
