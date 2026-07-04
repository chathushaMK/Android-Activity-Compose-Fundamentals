package com.example.practicle4
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.practicle4.R

class SummaryActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("LifeCycle", "SummaryActivity onCreate")

        setContentView(R.layout.activity_summary)
    }

    override fun onResume() {
        super.onResume()
        Log.d("LifeCycle", "SummaryActivity onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LifeCycle", "SummaryActivity onPause")
    }
}