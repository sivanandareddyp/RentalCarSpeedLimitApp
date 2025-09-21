package com.example.rentalcarspeedlimitapp.communication

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.rentalcarspeedlimitapp.R
import com.example.rentalcarspeedlimitapp.data.Customer

class FirebaseCommunicationService(private val context: Context) : CommunicationService {

    private val channelId = context.getString(R.string.speed_alert_channel)

    init {
        val channel = NotificationChannel(
            channelId,
            context.getString(R.string.firebase_speed_alerts),
            NotificationManager.IMPORTANCE_HIGH
        )
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.createNotificationChannel(channel)
    }

    override fun notifyCompany(customer: Customer, currentSpeed: Int) {
        println("🚨 [Firebase] Notifying company: Customer ${customer.name} exceeded speed $currentSpeed")
    }

    override fun alertUser(customer: Customer, currentSpeed: Int) {
        val builder = NotificationCompat.Builder(context, channelId)
            .setContentTitle(context.getString(R.string.firebase_speed_alert))
            .setContentText("Reduce speed! Current: $currentSpeed")
            .setSmallIcon(android.R.drawable.ic_dialog_alert)
            .setPriority(NotificationCompat.PRIORITY_HIGH)

        with(NotificationManagerCompat.from(context)) {
            notify(customer.id.hashCode(), builder.build())
        }
    }
}
