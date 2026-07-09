/* Assignment 7: Mobile Treasure Hunt
   Derek Casini / casinid@oregonstate.edu
   CS 492 / Oregon State University
 */
package com.example.mobiletreasurehunt.model

data class Clue(
    val latitude: Double,
    val longitude: Double,
    val clueText: String,
    val hintText: String
)
