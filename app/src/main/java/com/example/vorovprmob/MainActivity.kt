package com.example.vorovprmob

import android.os.Bundle
import androidx.activity.ComponentActivity
import com.example.vorovprmob.ui.theme.Typography
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(typography = Typography) {
                AppNavigation()
            }
        }
    }
}