/* Assignment 7: Mobile Treasure Hunt
   Derek Casini / casinid@oregonstate.edu
   CS 492 / Oregon State University
 */
package com.example.mobiletreasurehunt.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StartScreen(onStartGame: () -> Unit){
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        GeoHuntHeader()
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp, start = 20.dp, end = 20.dp)
                .verticalScroll(rememberScrollState())
                .weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text(
                "Welcome to GeoHunt, a treasure hunt where you will solve a series of riddles to find locations of interest on the Oregon State University campus. This app requires location services to be on as they are needed to determine if you are in the correct locations. Press start to receive your first riddle and see how fast you can complete all of the riddles.",
                fontSize = 30.sp,
                textAlign = TextAlign.Center,
                lineHeight = 40.sp
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                "Rules",
                fontSize = 30.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                "1. Ensure location services are on as they are required for this app.",
                fontSize = 30.sp,
                lineHeight = 40.sp
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                "2: Begin anywhere on the Oregon State Campus.",
                fontSize = 30.sp,
                lineHeight = 40.sp
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                "3: When you are ready, press start and you will receive your first riddle and the timer will start.",
                fontSize = 30.sp,
                lineHeight = 40.sp
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                "4. If you believe you are in the location the riddle is leading you to, click Found it! This button will check your location to ensure you are in the right location. If you are in the wrong spot, you will be notified and the timer will continue. If you are in the right spot, the timer will stop and you will be given a fun fact about the location.",
                fontSize = 30.sp,
                lineHeight = 40.sp
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                "5. When on the correct guess screen, you will be able to get your next riddle whenever you decide. Upon clicking the Next Clue button, you will be given another new riddle",
                fontSize = 30.sp,
                lineHeight = 40.sp
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                "6. Once the second riddle is solved, you will receive a fact about that location and the treasure hunt will be complete",
                fontSize = 30.sp,
                lineHeight = 40.sp
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            contentAlignment = Alignment.BottomCenter
        ){
            Button(
                onClick = onStartGame
            ) {
                Text("Start", fontSize = 30.sp)
            }
        }
    }
}