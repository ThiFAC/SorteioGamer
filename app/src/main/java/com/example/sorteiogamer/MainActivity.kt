package com.example.sorteiogamer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.sorteiogamer.navigation.NavGraph
import com.example.sorteiogamer.ui.theme.SorteioGamerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SorteioGamerTheme {
                NavGraph()
            }
        }
    }
}