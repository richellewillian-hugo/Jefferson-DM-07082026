package com.example.mylistapplication

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}



@Composable
fun MyApp(
    modifier: Modifier = Modifier
) {
    LazyColumnDemo()

}

@Composable
fun LazyColumnDemo() {
    val list = listOf("A", "B", "C", "D") + (0..100).map { it.toString() }

    LazyColumn(modifier = Modifier.fillMaxHeight()) {
        items(items = list) { item ->
            Log.d("COMPOSE", "This gets rendered: $item")
            when (item) {
                "A" -> Text(text = item, style = TextStyle(fontSize = 80.sp))
                "B" -> Button(onClick = {}) {
                    Text(text = item, style = TextStyle(fontSize = 80.sp))
                }
                "C" -> { /* Do Nothing */ }
                "D" -> Text(text = item)
                else -> Text(text = item, style = TextStyle(fontSize = 80.sp))
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun Greetingpreview() {
    MyApplicationTheme {
        MyApp()
    }
}