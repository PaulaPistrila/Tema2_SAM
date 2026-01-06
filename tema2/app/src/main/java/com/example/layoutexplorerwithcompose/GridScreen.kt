package com.example.layoutexplorerwithcompose


import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout


@Composable
fun GridScreen() {

    //ConstraintLayout permite pozitionarea elementelor relativ unele fata de altele -> similar cu GridLayout-ul din XML
    ConstraintLayout(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {


        val (b1, b2, b3) = createRefs()//referinte pt elementele din layout

 //mai jos am incercat sa patrez pozitia butoanelor din vechea aplicatie
        //butonul 1 e pus in coltul stanga sus
        Button(
            onClick = {},
            modifier = Modifier.constrainAs(b1) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
            }
        ) {
            Text("1")
        }

        //butonul 2 este pus sub si la dreapta butonului 1
        Button(
            onClick = {},
            modifier = Modifier.constrainAs(b2) {
                top.linkTo(b1.bottom, margin = 40.dp)
                start.linkTo(b1.end, margin = 40.dp)
            }
        ) {
            Text("2")
        }

        //butonul 3 e pus mai jos, spre partea dreapta
        Button(
            onClick = {},
            modifier = Modifier.constrainAs(b3) {
                top.linkTo(b2.bottom, margin = 40.dp)
                end.linkTo(parent.end)
            }
        ) {
            Text("3")
        }
    }
}

