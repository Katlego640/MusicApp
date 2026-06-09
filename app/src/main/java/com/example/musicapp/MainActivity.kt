package com.example.musicapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.musicapp.ui.theme.MusicAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MusicAppTheme {


                Column() {

                    Text("Welcome to music app")

                    Button(onClick = {
                        val intent = Intent(this@MainActivity, AddtoPlaylist::class.java)
                        startActivity(intent)

                    }
                    ) { Text("Add to playlist") }


                    Button(onClick = {}
                    ) {
                        Text("Detailed view")

                    }

                    Button(onClick = {
                        finishAffinity()

                    }
                    ) { Text("Exit") }


                }
            }
        }
    }
}