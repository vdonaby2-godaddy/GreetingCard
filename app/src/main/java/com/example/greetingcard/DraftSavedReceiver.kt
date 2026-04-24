package com.example.greetingcard

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast
/**
 * Learning-only receiver demonstrating [Context.sendBroadcast].
 *
 * For **in-app** state and UI updates, prefer a shared
 * [androidx.lifecycle.ViewModel], [kotlinx.coroutines.flow.Flow] (for example
 * Room `Flow` queries), or direct callbacks. Those stay lifecycle-aware and are
 * easier to test. **Broadcasts** are a better fit for **system**-wide events
 * or messaging that must cross app components without tight coupling; this
 * class exists to practice the broadcast API end-to-end.
 */
class DraftSavedReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val draftRowId = intent.getIntExtra(EXTRA_DRAFT_ROW_ID, INVALID_ROW_ID)
        Log.w(LOG_TAG, "Message saved and broadcast received")
        Toast.makeText(
            context,
            context.getString(R.string.message_saved, draftRowId),
            Toast.LENGTH_SHORT,
        ).show()
    }

    companion object {
        /** Use this string in Logcat search / tag filter (no spaces, easy to type). */
        const val LOG_TAG = "GreetingCardBroadcast"

        /** Row id of the persisted [com.example.greetingcard.data.local.GreetingDraftEntity]. */
        const val EXTRA_DRAFT_ROW_ID = "extra_draft_row_id"

        private const val INVALID_ROW_ID = -1
    }
}
