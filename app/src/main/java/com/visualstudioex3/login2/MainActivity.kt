package com.visualstudioex3.login2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.visualstudioex3.login2.ui.screens.LoginScreen
import com.visualstudioex3.login2.ui.theme.Login2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Login2Theme {
                LoginScreen()
            }
        }
    }
}
