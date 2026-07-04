package com.example.practicle4
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import com.example.practicle4.R

class WorkoutActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("LifeCycle", "WorkoutActivity onCreate")

        setContentView(R.layout.activity_workout)

        val button = findViewById<Button>(R.id.btnSummary)

        button.setOnClickListener {
            Log.d("BackStack", "Opening SummaryActivity")
            startActivity(Intent(this, SummaryActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        Log.d("LifeCycle", "WorkoutActivity onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LifeCycle", "WorkoutActivity onPause")
    }
}