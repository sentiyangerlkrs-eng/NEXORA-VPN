
package com.nexora.vpn

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private var connected = false
    private lateinit var status: TextView
    private lateinit var button: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(32, 32, 32, 32)
        layout.setBackgroundColor(Color.rgb(12, 15, 30))

        val title = TextView(this)
        title.text = "NEXORA VPN"
        title.textSize = 30f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        status = TextView(this)
        status.text = "Your connection is not active"
        status.textSize = 17f
        status.setTextColor(Color.LTGRAY)
        status.gravity = Gravity.CENTER
        status.setPadding(0, 40, 0, 40)

        button = TextView(this)
        button.text = "CONNECT"
        button.textSize = 22f
        button.gravity = Gravity.CENTER
        button.setTextColor(Color.WHITE)
        button.setBackgroundColor(Color.rgb(90, 65, 220))
        button.setPadding(50, 25, 50, 25)

        button.setOnClickListener {
            connected = !connected
            status.text = if (connected)
                "Demo mode — VPN not connected"
            else
                "Your connection is not active"

            button.text = if (connected) "DISCONNECT" else "CONNECT"
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(button)

        setContentView(layout)
    }
}
