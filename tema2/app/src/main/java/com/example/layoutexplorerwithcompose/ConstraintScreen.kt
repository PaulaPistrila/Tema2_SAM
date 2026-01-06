package com.example.layoutexplorerwithcompose

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.compose.ui.unit.dp

@Composable
fun ConstraintScreen() {

    //ConstraintLayout este folosit pt a demonstra pozitionarea elementelor relativ unele fata de altele
    ConstraintLayout(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        val (b1, b2, b3) = createRefs()

        //buton stanga sus
        Button(
            onClick = {},
            modifier = Modifier.constrainAs(b1) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
            }
        ) {
            Text("1")
        }

        //buton dreapta sus
        Button(
            onClick = {},
            modifier = Modifier.constrainAs(b2) {
                top.linkTo(parent.top)
                end.linkTo(parent.end)
            }
        ) {
            Text("2")
        }

        //buton pus sub primele doua, centrat
        Button(
            onClick = {},
            modifier = Modifier.constrainAs(b3) {
                top.linkTo(b1.bottom, margin = 32.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        ) {
            Text("3")
        }
    }
}

