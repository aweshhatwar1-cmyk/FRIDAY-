
package com.awesh.friday

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(8, 12, 28))
        }

        val title = TextView(this).apply {
            text = "F.R.I.D.A.Y."
            textSize = 36f
            setTextColor(Color.rgb(0, 220, 255))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "YOUR PERSONAL AI ASSISTANT"
            textSize = 14f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "\nSYSTEM ONLINE\n\nHello Boss. FRIDAY is ready."
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val micButton = Button(this).apply {
            text = "🎙 TALK TO FRIDAY"
            textSize = 16f
        }

        micButton.setOnClickListener {
            status.text = "Microphone feature coming soon, Boss."
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(status)

        root.addView(micButton)

        setContentView(root)
    }
}
