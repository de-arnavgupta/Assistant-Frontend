package com.arnavgpt.tbd_assistant.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.arnavgpt.tbd_assistant.ui.theme.TbdTheme

class MainActivity : ComponentActivity() {

    // For now, hardcode a userId to start; we’ll add onboarding/DataStore next.
    private val demoUserId = "b998eac0-348d-4689-8e97-5e93e5c71368"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TbdTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    AppNav(userId = demoUserId)
                }
            }
        }
    }
}