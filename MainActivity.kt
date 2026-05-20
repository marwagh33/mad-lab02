
package com.example.composebasicslab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            // Change composable here to test each exercise

            //GreetingCard()

            //BusinessCard()

            //FourQuadrantLayout()

            TaskCardPreview()

             //ComponentsShowcase()
        }
    }
}
