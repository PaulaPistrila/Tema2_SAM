package com.example.layoutexplorerwithcompose

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LayoutExplorerApp() {


    val navController = rememberNavController()// folosit pt navigarea intre ecranele aplicatiei

    // elementul Scaffold ma ajuta sa dau o structura de baza aplicatiei, cum sa arate elementele in ecran
    Scaffold(
        //bara de sus care e echivalenta TextView-ului din aplicatia veche
        topBar = {
            TopAppBar(
                title = { Text("Layout explorer") }
            )
        },

        //bara de navigare de jos care e echivalentul BottomNavigationView
        //aici am cele 4 butoane pt fiecare ecran in parte
        //am ales sa am 4 ecrane ca la aplicatia veche pt layout linear, grid, table, constraint
        bottomBar = {
            NavigationBar {

                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("linear") },
                    label = { Text("Linear") },
                    icon = {}
                )

                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("grid") },
                    label = { Text("Grid") },
                    icon = {}
                )

                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("table") },
                    label = { Text("Table") },
                    icon = {}
                )

                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("constraint") },
                    label = { Text("Constraint") },
                    icon = {}
                )
            }
        }
    ) { padding ->

        //NavHost este echivalentul FrameLayout-ului din aplicatia veche
        //aici se afiseaza ecranul corespunzator rutei curente
        NavHost(
            navController = navController,
            startDestination = "linear",
            modifier = Modifier.padding(padding)
        ) {
            composable("linear") { LinearScreen() }
            composable("grid") { GridScreen() }
            composable("table") { TableScreen() }
            composable("constraint") { ConstraintScreen() }
        }
    }
}