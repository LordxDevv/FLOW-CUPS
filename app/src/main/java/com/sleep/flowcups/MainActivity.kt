
package com.sleep.flowcups

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(12, 16, 28)
        window.navigationBarColor = Color.rgb(12, 16, 28)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 40, 28, 40)
            setBackgroundColor(Color.rgb(12, 16, 28))
        }

        val title = TextView(this).apply {
            text = "FLOW-CUPS"
            textSize = 34f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "GAMING ASSISTANT"
            textSize = 14f
            setTextColor(Color.rgb(220, 35, 55))
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(subtitle)

        val modules = listOf(
            "MACROS",
            "LAVA LAND",
            "LATENCY",
            "SETTINGS"
        )

        modules.forEach { module ->
            val button = Button(this).apply {
                text = module
                textSize = 16f
                setTextColor(Color.WHITE)
                setBackgroundColor(Color.rgb(190, 25, 45))
            }

            val params = LinearLayout.LayoutParams(
                -1, 65
            ).apply {
                setMargins(0, 18, 0, 0)
            }

            layout.addView(button, params)
        }

        setContentView(layout)
    }
}
