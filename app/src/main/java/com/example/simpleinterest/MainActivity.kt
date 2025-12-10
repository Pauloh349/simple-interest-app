package com.example.simpleinterest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.simpleinterest.ui.theme.SimpleinterestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SimpleinterestTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
                    SimpleInterest(modifier = Modifier.padding(20.dp))
                }
            }
        }
    }
}

@Composable
fun SimpleInterest(modifier: Modifier = Modifier) {
    var principle by remember { mutableStateOf("") }
    var rate by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {

        TextField(
            value = principle,
            onValueChange = { principle = it },
            label = { Text("Principal") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = rate,
            onValueChange = { rate = it },
            label = { Text("Rate (%)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = time,
            onValueChange = { time = it },
            label = { Text("Time (Years)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Calculate Button
        Button(
            onClick = {
                val p = principle.toDoubleOrNull()
                val r = rate.toDoubleOrNull()
                val t = time.toDoubleOrNull()

                result = if (p != null && r != null && t != null) {
                    ((p * r * t) / 100).toString()
                } else {
                    "Invalid input"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate Interest")
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Clear Button
        Button(
            onClick = {
                principle = ""
                rate = ""
                time = ""
                result = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Clear")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Answer: $result")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCalc() {
    SimpleinterestTheme {
        SimpleInterest()
    }
}
