package com.matias.multiplicationapp3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // this loads the game UI
        setContent {
            MultiplicationGame()
        }
    }
}

@Composable
fun MultiplicationGame() {
    var x by remember { mutableStateOf(0) }
    var y by remember { mutableStateOf(0) }
    var result by remember { mutableStateOf(0) }
    var choices by remember { mutableStateOf(listOf<Int>()) }

    var rights by remember { mutableStateOf(0) }
    var wrongs by remember { mutableStateOf(0) }
    var msg by remember { mutableStateOf("") }

    // makes a new question
    fun makeNew() {
        x = Random.nextInt(2, 13)
        y = Random.nextInt(2, 13)
        result = x * y

        val opts = mutableSetOf(result)
        while (opts.size < 4) {
            val maybe = result + Random.nextInt(-10, 10)
            if (maybe > 0) {
                opts.add(maybe)
            }
        }

        choices = opts.shuffled()
        msg = ""
    }

    // this runs once at start
    LaunchedEffect(true) {
        makeNew()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // question
        Text(text = "What is $x x $y?", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(20.dp))

        // option buttons
        for (opt in choices) {
            Button(
                onClick = {
                    if (opt == result) {
                        rights++
                        msg = "yesss :)"
                    } else {
                        wrongs++
                        msg = "nope :("
                    }
                    makeNew()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp)
            ) {
                Text(text = opt.toString())
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(msg)
        Spacer(modifier = Modifier.height(16.dp))

        // score
        Text("Right: $rights")
        Text("Wrong: $wrongs")

        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            rights = 0
            wrongs = 0
            msg = ""
            makeNew()
        }) {
            Text("Try again")
        }
    }
}