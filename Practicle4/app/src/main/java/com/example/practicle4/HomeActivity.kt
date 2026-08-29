package com.example.practicle4

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.example.practicle4.ui.theme.Practicle4Theme



class HomeActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Practicle4Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HomeScreen()
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("LifeCycle", "HomeActivity onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LifeCycle", "HomeActivity onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LifeCycle", "HomeActivity onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LifeCycle", "HomeActivity onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LifeCycle", "HomeActivity onDestroy")
    }
}

@Composable
fun HomeScreen() {
    val context = androidx.compose.ui.platform.LocalContext.current
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Q6: Fixed Text composable
        HelloText()

        // Q4: User Card
        UserCard(name = "Ushari", status = "Active")

        // Q3: Lifecycle Message
        ResumeOnlyMessage()

        // Q8: Counter Button
        CounterButton()

        // Q11: Vertically aligned list of 3 buttons
        ThreeButtonsList()

        // Q10: Launch with different task affinity
        Button(
            onClick = {
                val intent = Intent(context, SecondActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK
                }
                context.startActivity(intent)
            },
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Launch Q10 (New Task)")
        }
    }
}

@Composable
fun CounterButton() {
    var count by remember { mutableStateOf(0) }
    Button(
        onClick = { count++ },
        modifier = Modifier.padding(8.dp)
    ) {
        Text("Count is: $count")
    }
}

@Composable
fun ThreeButtonsList() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(16.dp)
    ) {
        Button(onClick = { }) { Text("Button 1") }
        Button(onClick = { }) { Text("Button 2") }
        Button(onClick = { }) { Text("Button 3") }
    }
}

@Composable
fun HelloText() {
    Text(
        text = "Hello",
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        textAlign = TextAlign.Center,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun UserCard(name: String, status: String) {
    Card(
        modifier = Modifier
            .padding(12.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = name, fontWeight = FontWeight.Bold)
            Text(text = status)
        }
    }
}

@Composable
fun ResumeOnlyMessage() {
    val lifecycleOwner = LocalLifecycleOwner.current
    var isResumed by remember { mutableStateOf(false) }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            isResumed = when (event) {
                Lifecycle.Event.ON_RESUME -> true
                Lifecycle.Event.ON_PAUSE -> false
                else -> isResumed
            }
        }

        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    if (isResumed) {
        Text("App is in RESUME state")
    }
}
