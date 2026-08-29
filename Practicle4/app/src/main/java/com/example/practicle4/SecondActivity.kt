package com.example.practicle4

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    private lateinit var emailEditText: EditText
    private var savedEmail: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        emailEditText = findViewById(R.id.emailEditText)



        // Q9: Restore data if it exists in savedInstanceState
        if (savedInstanceState != null) {
            savedEmail = savedInstanceState.getString("email_key")
            findViewById<TextView>(R.id.statusTextView).text = "Restored: $savedEmail"
        }

        // Q7: Override back button behavior with confirmation dialog
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                showExitConfirmationDialog()
            }
        })

        findViewById<Button>(R.id.btnSave).setOnClickListener {
            savedEmail = emailEditText.text.toString()
            findViewById<TextView>(R.id.statusTextView).text = "Saved: $savedEmail"
        }
    }

    // Q9: Save user-entered data across configuration changes
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("email_key", emailEditText.text.toString())
    }

    private fun showExitConfirmationDialog() {
        AlertDialog.Builder(this)
            .setTitle("Exit")
            .setMessage("Are you sure you want to go back?")
            .setPositiveButton("Yes") { _, _ ->
                finish() // Actually close the activity
            }
            .setNegativeButton("No", null)
            .show()
    }
}
