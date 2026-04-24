package com.fluper.curve_user_android.util

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.media.RingtoneManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.fluper.curve_user_android.R
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import java.lang.ref.WeakReference

class MyFirebaseMessagingService : FirebaseMessagingService() {
    private val contextRef: WeakReference<Context> = WeakReference(this)

    override fun onNewToken(token: String) {
        SharedPreference.get(this).deviceToken = token
    }

    override fun handleIntent(intent: Intent) {
        try {
            if (intent.extras != null) {
                val builder = RemoteMessage.Builder("MyFirebaseMessagingService")
                for (key in intent.extras!!.keySet()) {
                    builder.addData(key!!, intent.extras!![key].toString())
                }
                onMessageReceived(builder.build())
            } else {
                super.handleIntent(intent)
            }
        } catch (e: java.lang.Exception) {
            super.handleIntent(intent)
        }
    }

    override fun onMessageReceived(p0: RemoteMessage) {
        if (p0 != null) {
            if (p0.notification != null) {
                val title = p0.notification?.title
                val body = p0.notification?.body
                val rideMode = p0.data["status"]
                val intent =
                    Intent("com.example.UPDATE_ACTIVITY").apply { // Match the action name here
                        putExtra("RIDE_MODE", rideMode)
                    }
                // Send the broadcast
                LocalBroadcastManager.getInstance(this).sendBroadcast(intent)

                sendNotificationData(body, title)
            } else {
            }
        }
    }

    private fun sendNotificationData(
        body: String?,
        title: String?,

        ) {
        var intent: Intent? = null
//        intent = Intent(this, UserHomeActivity::class.java)
//            .putExtra("activityId", "bookingId")
//            .putExtra("notification", "notification")
//            .putExtra("bookingType", "type")

        var pendingIntent: PendingIntent = PendingIntent.getActivity(
            this,
            1,
            intent,
            PendingIntent.FLAG_IMMUTABLE
        )
        // Let's create a notification builder object


        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            pendingIntent = pendingIntent
        } else {
            pendingIntent = PendingIntent.getActivity(
                this,
                0, intent, PendingIntent.FLAG_UPDATE_CURRENT
            )
        }

        val builder =
            NotificationCompat.Builder(
                this,
                resources.getString(R.string.default_notification_channel_id)
            )
        // Create a notificationManager object
        val notificationManager = this.getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        // If android version is greater than 8.0 then create notification channel
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            // Create a notification channel
            val notificationChannel = NotificationChannel(
                resources.getString(R.string.default_notification_channel_id),
                getString(R.string.app_name),
                NotificationManager.IMPORTANCE_HIGH
            )
            // Set properties to notification channel
            notificationChannel.enableLights(true)
            notificationChannel.lightColor = Color.RED
            notificationChannel.enableVibration(true)
            notificationChannel.vibrationPattern = longArrayOf(100, 200, 300)

            // Pass the notificationChannel object to notificationManager
            notificationManager.createNotificationChannel(notificationChannel)
        }
        val defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
        // Set the notification parameters to the notification builder object
        builder.setContentTitle(title)
            .setContentText(body)
            .setSmallIcon(R.mipmap.ic_launcher_foreground)
            .setSound(defaultSoundUri)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
        // Set the image for the notification
        notificationManager.notify(1, builder.build())
    }

}
