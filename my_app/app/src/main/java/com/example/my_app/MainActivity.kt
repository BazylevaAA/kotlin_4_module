package com.example.my_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.my_app.ui.theme.My_appTheme
import com.example.my_app.ui.theme.RedBullBackground

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            My_appTheme {
                RedBullBackground {
                    ListScreen(items = SampleData.items)
                }
            }
        }
    }
}
