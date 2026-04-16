package com.mecharip.metrodemo

import android.app.Application
import android.util.Log
import com.mecharip.base.Graphs
import dev.zacsweers.metro.createGraphFactory

class App : Application() {

    override fun onCreate() {
        super.onCreate()
        Log.i("Default", "App # onCreate")
        val appGraph = createGraphFactory<AppGraph.Factory>().create(context = this)
        Graphs.add(appGraph)

        val userGraph = (appGraph as UserGraph.Parent).userGraphFactory.create(
            userId = "user123",
        )
        Log.d("Default", "userGraph=$userGraph")
        Log.d("Default", "viewModels=${appGraph.viewModels}")
    }
}
