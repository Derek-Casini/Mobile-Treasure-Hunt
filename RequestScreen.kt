/* Assignment 7: Mobile Treasure Hunt
   Derek Casini / casinid@oregonstate.edu
   CS 492 / Oregon State University
 */
package com.example.mobiletreasurehunt.ui

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobiletreasurehunt.model.Clue
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class GeoHuntViewModel : ViewModel() {
    var elapsedTime by mutableStateOf(0)
        private set
    private var job: Job? = null

    val clues = listOf(
        Clue(
            44.56519062056061, -123.27893472324925,
            "Go to the steps of the building with the most flags on campus",
            "It's not an academic building or a residence hall"
        ),
        Clue(44.5640815085089, -123.28055033495511,
            "Go to the most famous arch on campus",
            "It's also an iconic residence hall")
    )
    var currentClueIndex by mutableStateOf(0)
        private set
    fun startTimer(){
        if(job == null){
            job = viewModelScope.launch{
                while(true){
                    delay(1000)
                    elapsedTime++
                }
            }
        }
    }
    fun pauseTimer(){
        job?.cancel()
        job = null
    }
    fun reset(){
        pauseTimer()
        elapsedTime = 0
        currentClueIndex = 0
    }
    fun nextClue(): Boolean{
        return if(currentClueIndex < clues.size - 1){
            currentClueIndex++
            true
        } else{
            false
        }
    }
    fun getCurrentClue() = clues[currentClueIndex]
}