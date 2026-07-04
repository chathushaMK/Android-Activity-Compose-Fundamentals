package com.example.practicle4

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

open class BaseActivity : AppCompatActivity() {

    override fun onResume() {
        super.onResume()

        Toast.makeText(
            this,
            "Activity Resumed",
            Toast.LENGTH_SHORT
        ).show()
    }
}