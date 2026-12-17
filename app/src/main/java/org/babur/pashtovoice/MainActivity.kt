package org.babur.pashtovoice

import android.app.Activity
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.Voice
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private lateinit var status: TextView
    private lateinit var input: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 32, 24, 24)
            gravity = Gravity.CENTER_HORIZONTAL
        }
        val title = TextView(this).apply {
            text = "پښتو غږ\nPashto Voice"
            textSize = 26f
            gravity = Gravity.CENTER
        }
        status = TextView(this).apply {
            text = "غږیز انجن چمتو کېږي..."
            textSize = 16f
            setPadding(0, 24, 0, 16)
        }
        input = EditText(this).apply {
            hint = "خپل پښتو متن دلته ولیکئ"
            minLines = 5
            textSize = 20f
            gravity = Gravity.TOP
        }
        val speak = Button(this).apply {
            text = "▶ غږول"
            setOnClickListener {
                val text = input.text.toString().trim()
                if (text.isNotEmpty()) {
                    tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "pashto_text")
                }
            }
        }
        val stop = Button(this).apply {
            text = "■ بندول"
            setOnClickListener { tts?.stop() }
        }
        layout.addView(title)
        layout.addView(status)
        layout.addView(input, LinearLayout.LayoutParams(-1, 0, 1f))
        layout.addView(speak, LinearLayout.LayoutParams(-1, -2))
        layout.addView(stop, LinearLayout.LayoutParams(-1, -2))
        setContentView(layout)
    }

    override fun onInit(result: Int) {
        if (result != TextToSpeech.SUCCESS) {
            status.text = "د موبایل غږیز انجن فعال نه شو."
            return
        }
        val available = tts?.availableLanguages?.any { it.language.equals("ps", true) } == true
        status.text = if (available) {
            tts?.language = Locale("ps")
            "پښتو غږ په موبایل کې وموندل شو."
        } else {
            "په موبایل کې پښتو غږ ونه موندل شو. ځانګړې افلاین پښتو ډیټا لا د جوړولو/ازموینې په پړاو کې ده."
        }
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}
