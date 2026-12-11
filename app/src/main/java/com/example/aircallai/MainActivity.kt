
package com.example.aircallai

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(32, 32, 32, 32)

        val title = TextView(this)
        title.text = "AirCall AI"
        title.textSize = 30f
        title.gravity = Gravity.CENTER

        val status = TextView(this)
        status.text = "Your smart call assistant"
        status.textSize = 18f
        status.gravity = Gravity.CENTER

        val button = Button(this)
        button.text = "Start"
        button.setOnClickListener {
            status.text = "AirCall AI is ready"
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(button)

        setContentView(layout)
    }
}
