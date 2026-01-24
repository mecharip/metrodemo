package com.mecharip.metrodemo

import android.app.Application
import android.util.Log
import com.mecharip.base.Graphs
import dev.zacsweers.metro.createGraphFactory

class App : Application() {

    override fun onCreate() {
        super.onCreate()
        val appGraph = createGraphFactory<AppGraph.Factory>().create(context = this)
        Graphs.add(appGraph)

        val processors = appGraph.processors
        Log.d("Default", "processors=$processors")
    }
}