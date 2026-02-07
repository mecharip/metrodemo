package com.mecharip.metrodemo

import android.app.Application
import android.util.Log
import com.mecharip.base.CustomerId
import com.mecharip.base.Graphs
import dev.zacsweers.metro.createGraphFactory

class App : Application() {

    override fun onCreate() {
        super.onCreate()
        Log.i("Default", "App # onCreate")
        val appGraph = createGraphFactory<AppGraph.Factory>().create(context = this)
        Graphs.add(appGraph)

        val processors = appGraph.processors
        Log.d("Default", "processors=$processors")

        val payingCustomerGraph = (appGraph as PayingCustomerGraph.Parent).payingCustomerGraphFactory.create(
            customerId = CustomerId("customer123")
        )
        val userGraph = (appGraph as UserGraph.Parent).userGraphFactory.create(
            userId = "user123",
//            customerId = payingCustomerGraph.customerId,
//            paymentTier = payingCustomerGraph.paymentTier,
            payingCustomerGraph = payingCustomerGraph
        )
        val inventory = userGraph.inventory
        Log.d("Default", "inventory=$inventory")
    }
}
