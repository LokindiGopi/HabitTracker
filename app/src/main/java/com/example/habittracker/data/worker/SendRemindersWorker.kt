package com.example.habittracker.data.worker

import android.app.Notification
import android.app.NotificationChannel
import android.content.Context
import androidx.work.Data
import androidx.work.Worker
import androidx.work.WorkerParameters

class SendRemindersWorker(context: Context, workerParameters: WorkerParameters) :

    Worker(context, workerParameters) {

    override fun doWork(): Result {

        val title = inputData.getString("title")
        val message = inputData.getString("message")
        val notificationId = inputData.getInt("habit_id", 0)

        val notificationChannel = NotificationChannel(
            "habit_reminders",
            "Habit Reminders",
            android.app.NotificationManager.IMPORTANCE_DEFAULT
        )
        val manager =
            applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as android.app.NotificationManager
        manager.createNotificationChannel(notificationChannel)

        val notification = Notification.Builder(applicationContext, "habit_reminders")
            .setContentTitle(title)
            .setContentText(message)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .build()

        manager.notify(notificationId, notification)

        val outputData = Data.Builder()
            .putString("result", "Reminder sent for habit ID: $notificationId")
            .build()

        return Result.success(outputData)
    }
}