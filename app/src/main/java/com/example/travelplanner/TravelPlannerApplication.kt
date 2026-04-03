package com.example.travelplanner

import android.app.Application
import com.example.travelplanner.data.linkpreview.JsoupLinkPreviewService
import com.example.travelplanner.data.local.TravelDatabase
import com.example.travelplanner.data.repository.TravelRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class TravelPlannerApplication : Application() {

    val database by lazy { TravelDatabase.getInstance(this) }
    private val linkPreviewService by lazy { JsoupLinkPreviewService() }
    val repository by lazy { TravelRepository(database, linkPreviewService) }

    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        applicationScope.launch {
            repository.seedIfEmpty()
        }
    }
}
