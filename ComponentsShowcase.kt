package com.example.composebasicslab

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentsShowcase() {

    Scaffold(

        topBar = {
            TopAppBar(
                title = {
                    Text("Components")
                }
            )
        },

        floatingActionButton = {
            FloatingActionButton(onClick = {}) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = "CARD",
                    modifier = Modifier.padding(20.dp)
                )
            }

            Button(onClick = {}) {
                Text("Button")
            }

            OutlinedButton(onClick = {}) {
                Text("Outlined Button")
            }

            TextButton(onClick = {}) {
                Text("Text Button")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ComponentsShowcasePreview() {
    ComponentsShowcase()
}