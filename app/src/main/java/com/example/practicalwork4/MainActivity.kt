package com.example.practicalwork4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.practicalwork4.ui.theme.PracticalWork4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PracticalWork4Theme {
                CalculatorScreen()
            }
        }
    }
}

@Composable
fun CalculatorScreen() {
    var input1 by remember { mutableStateOf("") }
    var input2 by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var memory by remember { mutableStateOf<Double?>(null) }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Calculator", style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(16.dp))

            // Input fields
            OutlinedTextField(
                value = input1,
                onValueChange = { input1 = it },
                label = { Text("Number 1") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = input2,
                onValueChange = { input2 = it },
                label = { Text("Number 2") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            // Operation buttons
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { result = calculate(input1, input2, "+") }) { Text("+") }
                Button(onClick = { result = calculate(input1, input2, "-") }) { Text("-") }
                Button(onClick = { result = calculate(input1, input2, "*") }) { Text("*") }
                Button(onClick = { result = calculate(input1, input2, "/") }) { Text("/") }
            }

            Spacer(Modifier.height(20.dp))

            // Memory buttons
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {
                    // Save last result if it’s a valid number
                    memory = result.toDoubleOrNull()
                }) {
                    Text("MS")
                }
                Button(onClick = {
                    // Read from memory into first input
                    memory?.let {
                        input1 = it.toString()
                    }
                }) {
                    Text("MR")
                }
                Button(onClick = {
                    memory = null
                }) {
                    Text("MC")
                }
            }

            Spacer(Modifier.height(20.dp))

            // Display result and memory
            Text("Result: $result", style = MaterialTheme.typography.titleMedium)
            Text("Memory: ${memory ?: "Empty"}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}

// Helper function for calculations
fun calculate(n1: String, n2: String, op: String): String {
    val a = n1.toDoubleOrNull()
    val b = n2.toDoubleOrNull()
    if (a == null || b == null) return "Invalid input"

    return when (op) {
        "+" -> (a + b).toString()
        "-" -> (a - b).toString()
        "*" -> (a * b).toString()
        "/" -> if (b != 0.0) (a / b).toString() else "Cannot divide by 0"
        else -> ""
    }
}
