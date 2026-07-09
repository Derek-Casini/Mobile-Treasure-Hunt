/* Assignment 7: Mobile Treasure Hunt
   Derek Casini / casinid@oregonstate.edu
   CS 492 / Oregon State University
 */
package com.example.mobiletreasurehunt.ui

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import android.Manifest
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.mobiletreasurehunt.ui.GeoHuntHeader


@Composable
fun RequestScreen(
    onPermissionGranted: () -> Unit
){
    val launcher = rememberLauncherForActivityResult( contract = ActivityResultContracts.RequestPermission()) { granted ->
        if(granted){
            onPermissionGranted()
        }
    }
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        GeoHuntHeader()
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Do you allow this app to use location services?",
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
                    launcher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                }
            ) {
                Text("Yes", fontSize = 30.sp)
            }
        }
    }
}