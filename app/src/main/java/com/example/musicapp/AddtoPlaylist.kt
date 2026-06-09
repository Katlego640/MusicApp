package com.example.musicapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.musicapp.ui.theme.MusicAppTheme

class AddtoPlaylist : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MusicAppTheme {


                Column() {
                    Text("Welcome to music app")

                    Button(onClick = {


                    }) { Text("Song Title") }

                    Button(onClick = {

                    }) { Text("Artist Name") }

                    Button(onClick = {

                    }) { Text("Rate 1 - 5") }

                    Button(onClick = {

                    }) { Text("Comments") }

                    Row() {
                        Button(onClick = {

                        }) { Text("Save") }

                        Button(onClick = {
                            val intent = Intent(this@AddtoPlaylist, MainActivity::class.java)
                            startActivity(intent)

                        }) { Text("Home") }
                    }
                }
            }

        }
    }
}