package com.screenguard.privacy.screenfilter.learning.reminder

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.screenguard.privacy.screenfilter.R
import com.screenguard.privacy.screenfilter.learning.data.seed.LearningSeedData
import com.screenguard.privacy.screenfilter.learning.widget.StudyReminderWidgetProvider
import com.screenguard.privacy.screenfilter.ui.feature.main.MainActivity
import java.util.Calendar

class StudyReminderReceiver : BroadcastReceiver() {

    companion object {
        const val ACTION_STUDY_REMINDER = "com.screenguard.privacy.screenfilter.ACTION_STUDY_REMINDER"
        const val CHANNEL_ID = "viet_lingua_study_reminder"
        private const val NOTIFICATION_ID = 4022

        fun showStudyNotification(context: Context, isTest: Boolean = false) {
            createChannelIfNeeded(context)

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                val granted = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
                if (!granted) return
            }

            val config = ReminderPreferences.getConfig(context)
            val allVocabs = LearningSeedData.vocabularies().filter { vocab ->
                when (config.languageMode) {
                    ReminderConfig.MODE_EN -> vocab.language == LearningSeedData.LANG_EN
                    ReminderConfig.MODE_ZH -> vocab.language == LearningSeedData.LANG_ZH
                    else -> true
                }
            }
            val dayIndex = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
            val wordOfDay = allVocabs.getOrNull(dayIndex % allVocabs.size.coerceAtLeast(1))

            val title = if (isTest) {
                "⏰ Nhắc học lúc ${config.formattedTime()} (Thử nghiệm)"
            } else {
                "⏰ Đến giờ học ${config.languageLabel()} rồi!"
            }

            val body = if (wordOfDay != null) {
                val hv = if (wordOfDay.hanViet.isNotBlank()) " • ${wordOfDay.hanViet}" else ""
                "Từ hôm nay: ${wordOfDay.word} (${wordOfDay.phonetic}$hv) = ${wordOfDay.meaningVi}. Vào học 5 phút để giữ streak nhé!"
            } else {
                "Dành 5 phút ôn Flashcard để duy trì chuỗi ngày học của bạn nhé!"
            }

            val openIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            val pendingIntent = PendingIntent.getActivity(
                context,
                NOTIFICATION_ID,
                openIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val notification = NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_vl_learn)
                .setContentTitle(title)
                .setContentText(body)
                .setStyle(NotificationCompat.BigTextStyle().bigText(body))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)
                .setContentIntent(pendingIntent)
                .build()

            NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
        }

        private fun createChannelIfNeeded(context: Context) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                if (manager.getNotificationChannel(CHANNEL_ID) == null) {
                    val channel = NotificationChannel(
                        CHANNEL_ID,
                        "Nhắc nhở học ngôn ngữ",
                        NotificationManager.IMPORTANCE_HIGH
                    ).apply {
                        description = "Thông báo nhắc học Tiếng Anh & Tiếng Trung theo khung giờ đã cài đặt"
                    }
                    manager.createNotificationChannel(channel)
                }
            }
        }
    }

    override fun onReceive(context: Context, intent: Intent?) {
        val config = ReminderPreferences.getConfig(context)
        if (!config.enabled) return

        showStudyNotification(context, isTest = false)
        // Schedule next day's reminder at the same time
        ReminderScheduler.scheduleNextAlarm(context, config.hour, config.minute, forceNextDay = true)
        StudyReminderWidgetProvider.updateAllWidgets(context)
    }
}
