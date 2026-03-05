package com.jj.smarttrackerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.jj.smarttrackerapp.ui.theme.SmartTrackerAppTheme
import com.jj.smarttrackerapp.views.NavGraphController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SmartTrackerAppTheme {
                NavGraphController()
            }
        }
    }
}





@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SmartTrackerAppTheme {
        Column() {
           NavGraphController()
        }
    }
}
