/* Assignment 7: Mobile Treasure Hunt
   Derek Casini / casinid@oregonstate.edu
   CS 492 / Oregon State University
 */
package com.example.mobiletreasurehunt.model

import android.content.Context
import android.location.Location
import android.os.Looper
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.Priority
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

class LocationFinder(private val context: Context) {
    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
    suspend fun getCurrentLocation(): Location? = suspendCancellableCoroutine { cont ->
        val request = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 1000).build()
        val callback = object : LocationCallback(){
            override fun onLocationResult(result: LocationResult){
                cont.resume(result.lastLocation)
                fusedLocationClient.removeLocationUpdates(this)
            }
        }
        fusedLocationClient.requestLocationUpdates(request, callback, Looper.getMainLooper())
    }
    suspend fun isAtLocation(targetLatitude: Double, targetLongitude: Double, radiusMeters: Float = 50f): Boolean{
        val current = getCurrentLocation() ?: return false
        val results = FloatArray(1)
        Location.distanceBetween(
            current.latitude, current.longitude,
            targetLatitude, targetLongitude,
            results
        )
        return results[0] <= radiusMeters
    }
}