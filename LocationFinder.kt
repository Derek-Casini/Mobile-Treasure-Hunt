/* Assignment 7: Mobile Treasure Hunt
   Derek Casini / casinid@oregonstate.edu
   CS 492 / Oregon State University
 */
package com.example.mobiletreasurehunt.model

fun FormatTime(seconds: Int): String{
    val mins = seconds / 60
    val secs = seconds % 60
    return String.format("%02d:%02d", mins, secs)
}