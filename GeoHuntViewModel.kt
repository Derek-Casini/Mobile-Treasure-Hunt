/* Assignment 7: Mobile Treasure Hunt
   Derek Casini / casinid@oregonstate.edu
   CS 492 / Oregon State University
 */
package com.example.mobiletreasurehunt.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
fun CompletedScreen(
    viewModel: GeoHuntViewModel,
    onHomeClick: () -> Unit
){
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        GeoHuntHeader()
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Treasure Hunt Completed!", fontSize = 30.sp)
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                "Weatherford Hall is the oldest residence hall at OSU",
                fontSize = 30.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                "Time: ${FormatTime(viewModel.elapsedTime)}",
                fontSize = 30.sp,
                textAlign = TextAlign.Center
            )
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 20.dp),
            contentAlignment = Alignment.BottomCenter
        ){
            Button(
                onClick = {
                    viewModel.reset()
                    onHomeClick()
                }
            ){
                Text("Home", fontSize = 30.sp)
            }
        }
    }
}