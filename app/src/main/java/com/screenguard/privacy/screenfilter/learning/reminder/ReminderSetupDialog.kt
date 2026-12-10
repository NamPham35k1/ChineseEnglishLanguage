package com.screenguard.privacy.screenfilter.learning.reminder

import android.app.TimePickerDialog
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.os.Build
import android.view.LayoutInflater
import android.widget.Toast
import androidx.core.content.ContextCompat
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.button.MaterialButton
import com.screenguard.privacy.screenfilter.R
import com.screenguard.privacy.screenfilter.databinding.DialogReminderSetupBinding
import com.screenguard.privacy.screenfilter.learning.widget.StudyReminderWidgetProvider

object ReminderSetupDialog {

    fun show(
        context: Context,
        onNeedNotificationPermission: (onGranted: () -> Unit) -> Unit
    ) {
        val dialog = BottomSheetDialog(context)
        val binding = DialogReminderSetupBinding.inflate(LayoutInflater.from(context))
        dialog.setContentView(binding.root)

        var workingConfig = ReminderPreferences.getConfig(context)

        fun render() {
            binding.switchEnableReminder.isChecked = workingConfig.enabled
            binding.tvSelectedTime.text = "${workingConfig.formattedTime()} (${workingConfig.slotLabel()})"

            val slotPairs: List<Pair<MaterialButton, Pair<Int, Int>>> = listOf(
                binding.btnSlotMorning to (7 to 30),
                binding.btnSlotNoon to (12 to 30),
                binding.btnSlotEvening to (20 to 0),
                binding.btnSlotNight to (22 to 0)
            )
            slotPairs.forEach { (btn, hm) ->
                val active = workingConfig.hour == hm.first && workingConfig.minute == hm.second
                btn.setBackgroundColor(
                    ContextCompat.getColor(context, if (active) R.color.vl_orange else R.color.vl_surface)
                )
                btn.setTextColor(
                    ContextCompat.getColor(context, if (active) R.color.white else R.color.vl_text_primary)
                )
            }

            val modePairs = listOf(
                binding.btnModeBoth to ReminderConfig.MODE_BOTH,
                binding.btnModeEn to ReminderConfig.MODE_EN,
                binding.btnModeZh to ReminderConfig.MODE_ZH
            )
            modePairs.forEach { (btn, mode) ->
                val active = workingConfig.languageMode == mode
                btn.setBackgroundColor(
                    ContextCompat.getColor(context, if (active) R.color.vl_blue else R.color.vl_surface)
                )
                btn.setTextColor(
                    ContextCompat.getColor(context, if (active) R.color.white else R.color.vl_text_primary)
                )
            }
        }

        render()

        binding.switchEnableReminder.setOnCheckedChangeListener { _, isChecked ->
            workingConfig = workingConfig.copy(enabled = isChecked)
        }

        binding.btnSlotMorning.setOnClickListener {
            workingConfig = workingConfig.copy(enabled = true, hour = 7, minute = 30)
            render()
        }
        binding.btnSlotNoon.setOnClickListener {
            workingConfig = workingConfig.copy(enabled = true, hour = 12, minute = 30)
            render()
        }
        binding.btnSlotEvening.setOnClickListener {
            workingConfig = workingConfig.copy(enabled = true, hour = 20, minute = 0)
            render()
        }
        binding.btnSlotNight.setOnClickListener {
            workingConfig = workingConfig.copy(enabled = true, hour = 22, minute = 0)
            render()
        }

        val openTimePicker = {
            TimePickerDialog(
                context,
                { _, selectedHour, selectedMinute ->
                    workingConfig = workingConfig.copy(
                        enabled = true,
                        hour = selectedHour,
                        minute = selectedMinute
                    )
                    render()
                },
                workingConfig.hour,
                workingConfig.minute,
                true
            ).show()
        }
        binding.btnPickCustomTime.setOnClickListener { openTimePicker() }
        binding.cardCustomTime.setOnClickListener { openTimePicker() }

        binding.btnModeBoth.setOnClickListener {
            workingConfig = workingConfig.copy(languageMode = ReminderConfig.MODE_BOTH)
            render()
        }
        binding.btnModeEn.setOnClickListener {
            workingConfig = workingConfig.copy(languageMode = ReminderConfig.MODE_EN)
            render()
        }
        binding.btnModeZh.setOnClickListener {
            workingConfig = workingConfig.copy(languageMode = ReminderConfig.MODE_ZH)
            render()
        }

        binding.btnTestNotification.setOnClickListener {
            onNeedNotificationPermission {
                ReminderPreferences.saveConfig(context, workingConfig)
                StudyReminderReceiver.showStudyNotification(context, isTest = true)
                Toast.makeText(context, "Đã gửi thông báo thử!", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnPinDeviceWidget.setOnClickListener {
            requestPinWidget(context)
        }

        binding.btnSaveReminder.setOnClickListener {
            val saveAction = {
                ReminderScheduler.applyConfig(context, workingConfig)
                val msg = if (workingConfig.enabled) {
                    "Đã bật nhắc học lúc ${workingConfig.formattedTime()} hằng ngày!"
                } else {
                    "Đã tắt nhắc nhở học tập."
                }
                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                dialog.dismiss()
            }

            if (workingConfig.enabled) {
                onNeedNotificationPermission(saveAction)
            } else {
                saveAction()
            }
        }

        dialog.show()
    }

    fun requestPinWidget(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = AppWidgetManager.getInstance(context)
            val provider = ComponentName(context, StudyReminderWidgetProvider::class.java)
            if (manager.isRequestPinAppWidgetSupported) {
                manager.requestPinAppWidget(provider, null, null)
                return
            }
        }
        Toast.makeText(
            context,
            "Nhấn giữ màn hình chính thiết bị → Chọn Widget → VietLingua để thêm Widget.",
            Toast.LENGTH_LONG
        ).show()
    }
}
