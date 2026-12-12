package com.zabermm.cartoncounter

import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts

class MainActivity : ComponentActivity() {

    private lateinit var preview: ImageView
    private lateinit var status: TextView

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    private val picker = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            preview.setImageURI(uri)
            status.text = "ছবি নির্বাচন করা হয়েছে।"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(28), dp(20), dp(28))
            setBackgroundColor(Color.rgb(245, 247, 250))
        }

        scroll.addView(layout)
        setContentView(scroll)

        val title = TextView(this).apply {
            text = "AI CARTON COUNTER"
            textSize = 25f
            setTextColor(Color.rgb(25, 45, 75))
            gravity = Gravity.CENTER
            setTypeface(null, android.graphics.Typeface.BOLD)
        }

        val subtitle = TextView(this).apply {
            text = "Smart Carton Detection System"
            textSize = 14f
            gravity = Gravity.CENTER
            setTextColor(Color.DKGRAY)
        }

        preview = ImageView(this).apply {
            setBackgroundColor(Color.rgb(220, 226, 235))
            scaleType = ImageView.ScaleType.FIT_CENTER
            contentDescription = "Selected carton photo"
        }

        status = TextView(this).apply {
            text = "প্রথমে একটি কার্টনের ছবি নির্বাচন করো।"
            textSize = 14f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
        }

        val chooseButton = Button(this).apply {
            text = "ছবি নির্বাচন করুন"
            setOnClickListener {
                picker.launch("image/*")
            }
        }

        val countButton = Button(this).apply {
            text = "AI দিয়ে গণনা"
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "AI সার্ভার পরবর্তী ধাপে যুক্ত হবে।",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        layout.addView(title)
        layout.addView(subtitle)

        layout.addView(
            Space(this),
            LinearLayout.LayoutParams(1, dp(24))
        )

        layout.addView(
            preview,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                dp(280)
            )
        )

        layout.addView(status)
        layout.addView(chooseButton)
        layout.addView(countButton)
    }
}
