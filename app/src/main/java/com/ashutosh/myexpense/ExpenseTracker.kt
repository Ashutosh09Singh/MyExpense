package com.ashutosh.myexpense

import android.app.Application
import android.content.Context
import android.content.Intent
import android.content.res.Configuration.UI_MODE_NIGHT_NO
import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.content.ContextCompat
import com.ashutosh.myexpense.data.preference.AppPreferences
import com.ashutosh.myexpense.data.preference.getPersistentNotificationsEnabled
import com.ashutosh.myexpense.data.preference.setResettableToDefault
import com.ashutosh.myexpense.service.DataExportService
import com.ashutosh.myexpense.service.PersistentNotificationService
import com.ashutosh.myexpense.service.getServiceStateCold
import com.ashutosh.myexpense.service.setServiceState
import dagger.hilt.android.HiltAndroidApp
import kotlin.system.exitProcess
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@HiltAndroidApp
class ExpenseTracker : Application() {

    override fun onCreate() {
        super.onCreate()

        CoroutineScope(Dispatchers.IO).launch {
            AppPreferences.setResettableToDefault(applicationContext)

            applicationContext.setServiceState(
                DataExportService.SERVICE_NAME,
                applicationContext.getServiceStateCold(DataExportService::class.java),
            )

            applicationContext.setServiceState(
                PersistentNotificationService.SERVICE_NAME,
                applicationContext.getServiceStateCold(PersistentNotificationService::class.java),
            )
            if (AppPreferences.getPersistentNotificationsEnabled(applicationContext).first()) {
                PersistentNotificationService.start(applicationContext)
            }
        }
    }

    override fun attachBaseContext(base: Context?) {
        val context = base?.let { ContextCompat.getContextForLanguage(it) }
        super.attachBaseContext(context)
    }

    companion object {
        /**
         * restarts the app
         *
         * @param context app context
         */
        fun restart(context: Context) {
            val intent = context.packageManager.getLaunchIntentForPackage(context.packageName)
            intent!!.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            context.startActivity(intent)
            exitProcess(0)
        }
    }
}

const val DAY_IN_MILIS: Long = 86400000

const val APPLICATION_NAME = "Arru"

@Preview(
    group = "Expanded",
    name = "Dark",
    showBackground = true,
    uiMode = UI_MODE_NIGHT_YES,
    device = Devices.PIXEL_FOLD,
)
@Preview(
    group = "Expanded",
    name = "Light",
    showBackground = true,
    uiMode = UI_MODE_NIGHT_NO,
    device = Devices.PIXEL_FOLD,
)
annotation class ExpandedPreviews
