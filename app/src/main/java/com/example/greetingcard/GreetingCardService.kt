package com.example.greetingcard

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.widget.Toast

/**
 * A minimal **started** service: Android calls [onStartCommand] after [android.content.Context.startService].
 * This class does not support binding ([onBind] returns null).
 *
 * On recent Android versions, starting a background service while the app is not eligible
 * (for example, from the background with no foreground exemption) is restricted. Prefer
 * starting from UI code while the user is in your app, use a **foreground** service with a
 * notification for ongoing work, or [androidx.work.WorkManager] for deferrable background jobs.
 *
 * Background execution limits: https://developer.android.com/about/versions/oreo/background
 */
class GreetingCardService : Service() {

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val action = intent?.action ?: ACTION_PROCESS
        if (action == ACTION_PROCESS) {
            Toast.makeText(
                applicationContext,
                R.string.service_demo_started,
                Toast.LENGTH_SHORT,
            ).show()
        }
        stopSelf(startId)
        return START_NOT_STICKY
    }

    companion object {
        const val ACTION_PROCESS = "com.example.greetingcard.action.PROCESS"
    }
}
