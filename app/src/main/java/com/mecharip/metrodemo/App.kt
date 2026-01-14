package com.mecharip.metrodemo

import android.app.Application
import dev.zacsweers.metro.createGraphFactory
import com.mecharip.base.Graphs

class App : Application() {

    override fun onCreate() {
        super.onCreate()
        val appGraph = createGraphFactory<AppGraph.Factory>().create(context = this)
        Graphs.add(appGraph)
    }
}