package com.umn.lab_week_02_b

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button // Added import
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import com.google.android.material.textfield.TextInputEditText


class ResultActivity : AppCompatActivity() {
    companion object {
        private const val COLOR_KEY = "COLOR_KEY"
        private const val ERROR_KEY = "ERROR_KEY"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val colorCode = intent.getStringExtra(COLOR_KEY)
        val backgroundScreen = findViewById<ConstraintLayout>(R.id.background_screen)
        val resultMessage = findViewById<TextView>(R.id.color_code_result_message)
        val buttonBackToMain = findViewById<Button>(R.id.button_back_to_main) // Find the button

        if (colorCode != null) {
            try {
                backgroundScreen.setBackgroundColor(Color.parseColor("#$colorCode"))
                resultMessage.text = getString(R.string.color_code_result_message, colorCode.uppercase())
            } catch (ex: IllegalArgumentException) {
                Intent().let {
                    errorIntent ->
                    errorIntent.putExtra(ERROR_KEY, true)
                    setResult(Activity.RESULT_OK, errorIntent)
                    finish()
                    return // Return early if there's an error and we finish
                }
            }
        } else {
            // Handle the case where colorCode is null, perhaps show an error or finish
            Toast.makeText(this, "Error: No color code received", Toast.LENGTH_LONG).show()
            finish()
            return // Return early
        }

        buttonBackToMain.setOnClickListener { // Set OnClickListener
            finish() // Simply finish ResultActivity to go back
        }
    }
}
