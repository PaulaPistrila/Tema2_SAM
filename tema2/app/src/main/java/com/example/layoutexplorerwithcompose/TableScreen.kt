package com.example.layoutexplorerwithcompose

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TableScreen() {

    //column = tabelul
    //un Row = un rand in tabel
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        //rand 1
        Row {
            Button(onClick = {}) { Text("1") }
            Spacer(modifier = Modifier.width(16.dp))
            Button(onClick = {}) { Text("2") }
        }

        //rand 2
        Row(modifier = Modifier.padding(start = 60.dp)) {
            Button(onClick = {}) { Text("3") }
            Spacer(modifier = Modifier.width(16.dp))
            Button(onClick = {}) { Text("4") }
        }

        //rand 3
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(onClick = {}) { Text("5") }
            Button(onClick = {}) { Text("6") }
        }
    }
}

