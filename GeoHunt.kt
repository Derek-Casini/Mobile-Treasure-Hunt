/* Assignment 7: Mobile Treasure Hunt
   Derek Casini / casinid@oregonstate.edu
   CS 492 / Oregon State University
 */
package com.example.mobiletreasurehunt.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.example.mobiletreasurehunt.model.LocationFinder
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import com.example.mobiletreasurehunt.model.FormatTime

@Composable
fun ClueScreen(
    viewModel: GeoHuntViewModel,
    onQuit: () -> Unit,
    onCorrectLocation: () -> Unit,
    onGameComplete: () -> Unit
){
    var showWrongPopup by remember { mutableStateOf(false) }
    var showHint by remember { mutableStateOf(false) }
    LaunchedEffect(Unit){
        viewModel.startTimer()
    }
    val (latitude, longitude, clueText, hintText) = viewModel.getCurrentClue()
    val context = LocalContext.current
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        GeoHuntHeader()
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text(
                "Time: ${FormatTime(viewModel.elapsedTime)}",
                fontSize = 30.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                "Clue: $clueText",
                fontSize = 30.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            if(showHint){
                Text("Hint: $hintText", fontSize = 30.sp)
            }
            if (!showHint) {
                Button(onClick = { showHint = true }) {
                    Text("Hint", fontSize = 30.sp)
                }
            }
        }
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.BottomCenter
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(onClick = {
                    viewModel.reset()
                    onQuit()
                }) {
                    Text("Quit", fontSize = 30.sp)
                }
                Button(
                    onClick = {
                        val locationFinder = LocationFinder(context)
                        CoroutineScope(Dispatchers.Main).launch {
                            val atCorrectLocation = locationFinder.isAtLocation(latitude, longitude)
                            if (atCorrectLocation) {
                                viewModel.pauseTimer()
                                val movedToNext = viewModel.nextClue()
                                if (movedToNext) {
                                    onCorrectLocation()
                                } else {
                                    onGameComplete()
                                }
                            } else {
                                showWrongPopup = true
                                delay(2000)
                                showWrongPopup = false
                            }
                        }
                    }
                ) {
                    Text("Found It!", fontSize = 30.sp)
                }
            }
        }
    }
    if(showWrongPopup){
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ){
            Text(
                "Wrong Location!",
                color = Color.Red,
                fontSize = 30.sp
            )
        }
    }
}