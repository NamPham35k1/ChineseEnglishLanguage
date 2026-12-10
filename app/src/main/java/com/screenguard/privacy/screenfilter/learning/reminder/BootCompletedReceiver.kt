package com.screenguard.privacy.screenfilter.learning.reminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.screenguard.privacy.screenfilter.learning.widget.StudyReminderWidgetProvider

class BootCompletedReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val action = intent?.action ?: return
        if (action == Intent.ACTION_BOOT_COMPLETED || action == Intent.ACTION_MY_PACKAGE_REPLACED) {
            val config = ReminderPreferences.getConfig(context)
            if (config.enabled) {
                ReminderScheduler.scheduleNextAlarm(context, config.hour, config.minute)
            }
            StudyReminderWidgetProvider.updateAllWidgets(context)
        }
    }
}
