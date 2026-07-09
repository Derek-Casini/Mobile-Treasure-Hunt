/* Assignment 7: Mobile Treasure Hunt
   Derek Casini / casinid@oregonstate.edu
   CS 492 / Oregon State University
 */
package com.example.mobiletreasurehunt.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mobiletreasurehunt.model.FormatTime

@Composable
fun NextClueScreen(
    viewModel: GeoHuntViewModel,
    onNextClue: () -> Unit
){
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GeoHuntHeader()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Clue Solved!",
                fontSize = 30.sp,
                textAlign = TextAlign.Center
            )
            Text(
                "The Memorial Union has 137 different national flags",
                fontSize = 30.sp,
                textAlign = TextAlign.Center
            )
            Text(
                "Time: ${FormatTime(viewModel.elapsedTime)}",
                fontSize = 30.sp,
                textAlign = TextAlign.Center
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 20.dp),
                contentAlignment = Alignment.BottomCenter
            ) {
                Button(
                    onClick = {
                        viewModel.nextClue()
                        onNextClue()
                    }
                ) {
                    Text("Next Clue", fontSize = 30.sp)
                }
            }
        }
    }
}