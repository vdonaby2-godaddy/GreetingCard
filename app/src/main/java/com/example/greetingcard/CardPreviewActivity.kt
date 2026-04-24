package com.example.greetingcard

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NavUtils
import com.example.greetingcard.databinding.ActivityCardPreviewBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CardPreviewActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val binding = ActivityCardPreviewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.previewToolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        if (savedInstanceState == null) {
            val name = intent.getStringExtra(EXTRA_RECIPIENT_NAME).orEmpty()
            val message = intent.getStringExtra(EXTRA_MESSAGE).orEmpty()
            supportFragmentManager.beginTransaction()
                .replace(
                    R.id.preview_activity_container,
                    CardPreviewFragment.newInstance(name, message),
                )
                .commit()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        NavUtils.navigateUpFromSameTask(this)
        startService(Intent(this, GreetingCardBackService::class.java))
        return true
    }

    companion object {
        const val EXTRA_RECIPIENT_NAME = "com.example.greetingcard.extra.RECIPIENT_NAME"
        const val EXTRA_MESSAGE = "com.example.greetingcard.extra.MESSAGE"

        fun createIntent(context: Context, recipientName: String, message: String): Intent =
            Intent(context, CardPreviewActivity::class.java).apply {
                putExtra(EXTRA_RECIPIENT_NAME, recipientName)
                putExtra(EXTRA_MESSAGE, message)
            }
    }
}
