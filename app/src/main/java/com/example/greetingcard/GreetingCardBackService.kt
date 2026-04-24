package com.example.greetingcard

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.widget.Toast

class GreetingCardBackService : Service() {
    override fun onBind(p0: Intent?): IBinder? {
        TODO("Not yet implemented")
    }

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {
        Toast.makeText(this, R.string.return_to_home_screen, Toast.LENGTH_SHORT).show()
        return START_NOT_STICKY;
    }


}