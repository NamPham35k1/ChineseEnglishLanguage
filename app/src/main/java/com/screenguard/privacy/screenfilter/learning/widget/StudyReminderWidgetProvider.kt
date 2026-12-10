package com.screenguard.privacy.screenfilter.learning.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.screenguard.privacy.screenfilter.R
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import com.screenguard.privacy.screenfilter.learning.reminder.ReminderConfig
import com.screenguard.privacy.screenfilter.learning.reminder.ReminderPreferences
import com.screenguard.privacy.screenfilter.ui.feature.main.MainActivity
import java.util.Calendar

class StudyReminderWidgetProvider : AppWidgetProvider() {

    companion object {
        const val EXTRA_OPEN_REMINDER_DIALOG = "extra_open_reminder_dialog"

        fun updateAllWidgets(context: Context) {
            val appContext = context.applicationContext
            val manager = AppWidgetManager.getInstance(appContext)
            val component = ComponentName(appContext, StudyReminderWidgetProvider::class.java)
            val ids = manager.getAppWidgetIds(component)
            if (ids.isEmpty()) return
            ids.forEach { appWidgetId ->
                updateSingleWidget(appContext, manager, appWidgetId)
            }
        }

        private fun updateSingleWidget(
            context: Context,
            appWidgetManager: AppWidgetManager,
            appWidgetId: Int
        ) {
            val views = RemoteViews(context.packageName, R.layout.widget_study_reminder)
            val config = ReminderPreferences.getConfig(context)

            val learningPrefs = context.getSharedPreferences("viet_lingua_prefs", Context.MODE_PRIVATE)
            val streak = learningPrefs.getInt("streak_days", 1).coerceAtLeast(1)
            val dailyGoal = learningPrefs.getInt("daily_goal", 10)
            val todayLearned = learningPrefs.getInt("today_learned", 0)

            // Word of the day
            val pool = LearningSeedData.vocabularies().filter { vocab ->
                when (config.languageMode) {
                    ReminderConfig.MODE_EN -> vocab.language == LearningSeedData.LANG_EN
                    ReminderConfig.MODE_ZH -> vocab.language == LearningSeedData.LANG_ZH
                    else -> true
                }
            }
            val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
            val word = pool.getOrNull(dayOfYear % pool.size.coerceAtLeast(1))

            views.setTextViewText(
                R.id.tvWidgetTimeBadge,
                if (config.enabled) "⏰ ${config.formattedTime()} (${config.slotLabel()})" else "🔕 Chưa bật nhắc"
            )

            if (word != null) {
                views.setTextViewText(
                    R.id.tvWidgetWord,
                    "${word.word} (${word.phonetic}) — ${word.meaningVi}"
                )
            }

            views.setTextViewText(
                R.id.tvWidgetSub,
                "🔥 $streak ngày • Hôm nay: $todayLearned/$dailyGoal từ • ${config.languageLabel()}"
            )

            // Tap Study Now / Root -> Open MainActivity
            val studyIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            val studyPending = PendingIntent.getActivity(
                context,
                1001,
                studyIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widgetRoot, studyPending)
            views.setOnClickPendingIntent(R.id.btnWidgetStudyNow, studyPending)

            // Tap Config -> Open MainActivity with flag to open Reminder Time-Slot Dialog
            val configIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                putExtra(EXTRA_OPEN_REMINDER_DIALOG, true)
            }
            val configPending = PendingIntent.getActivity(
                context,
                1002,
                configIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.btnWidgetConfig, configPending)
            views.setOnClickPendingIntent(R.id.tvWidgetTimeBadge, configPending)

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        updateAllWidgets(context)
    }
}
