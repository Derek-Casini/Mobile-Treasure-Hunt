/* Assignment 7: Mobile Treasure Hunt
   Derek Casini / casinid@oregonstate.edu
   CS 492 / Oregon State University
 */
package com.example.mobiletreasurehunt.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun GeoHuntHeader(){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF6650a4))
            .padding(vertical = 20.dp),
        contentAlignment = Alignment.Center
    ){
        Text(
            "GeoHunt",
            color = Color.White,
            fontSize = 30.sp
        )
    }
}

@Composable
fun GeoHunt(){
    val navController = rememberNavController()
    val geoHuntViewModel: GeoHuntViewModel = viewModel()
    NavHost(
        navController = navController,
        startDestination = "request"
    ) {
        composable("request") {
            RequestScreen(
                onPermissionGranted = {
                    navController.navigate("start") {
                        popUpTo("request") {
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable("start") {
            StartScreen(
                onStartGame = {
                    navController.navigate("clue")
                }
            )
        }
        composable("clue") {
            ClueScreen(
                viewModel = geoHuntViewModel,
                onQuit = {
                    navController.navigate("start")
                },
                onCorrectLocation = {
                    navController.navigate("solved")
                },
                onGameComplete = {
                    navController.navigate("complete")
                }
            )
        }
        composable("solved"){
            NextClueScreen(
                viewModel = geoHuntViewModel,
                onNextClue = {
                    navController.navigate("clue")
                }
            )
        }
        composable("complete"){
            CompletedScreen(
                viewModel = geoHuntViewModel,
                onHomeClick = {
                    navController.navigate("start")
                }
            )
        }
    }
}


