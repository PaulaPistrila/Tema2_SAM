package com.example.layoutexplorerwithcompose

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LinearScreen() {

    //column este echivalentul unui LinearLayout vertical
    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        //row este echivalentul unui LinearLayout orizontal
        Row {
            Button(onClick = {}) { Text("1") }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {}) { Text("2") }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            Button(onClick = {}) { Text("3") }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {}) { Text("4") }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {}) { Text("5") }
        }
    }
}

