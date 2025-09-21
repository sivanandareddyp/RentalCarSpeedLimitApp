package com.example.rentalcarspeedlimitapp.communication

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.rentalcarspeedlimitapp.R
import com.example.rentalcarspeedlimitapp.data.Customer

class AwsCommunicationService(private val context: Context) : CommunicationService {

    private val channelId = context.getString(R.string.aws_speed_alert_channel)

    init {
        // Create a notification channel if not already present
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (manager.getNotificationChannel(channelId) == null) {
            val channel = NotificationChannel(
                channelId,
                context.getString(R.string.aws_speed_alerts),
                NotificationManager.IMPORTANCE_HIGH
            )
            manager.createNotificationChannel(channel)
        }
    }

    override fun notifyCompany(customer: Customer, currentSpeed: Int) {
        // In real scenario, call AWS SNS/SQS APIs here
        println("🚨 [AWS] Notifying company: Customer ${customer.name} exceeded speed $currentSpeed")
    }

    override fun alertUser(customer: Customer, currentSpeed: Int) {
        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_alert)
            .setContentTitle(context.getString(R.string.aws_speed_alert))
            .setContentText("Hi ${customer.name}, you exceeded the speed limit! Current: $currentSpeed km/h")
            .setPriority(NotificationCompat.PRIORITY_HIGH)

        with(NotificationManagerCompat.from(context)) {
            notify(customer.id.hashCode(), builder.build())
        }
    }
}

