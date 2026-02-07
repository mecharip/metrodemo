package com.mecharip.metrodemo

import android.content.Context
import com.mecharip.base.CustomerId
import com.mecharip.base.Inventory
import com.mecharip.base.PayingCustomerScope
import com.mecharip.base.PaymentTier
import com.mecharip.base.PluggableGraph
import com.mecharip.base.UserScope
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.GraphExtension
import dev.zacsweers.metro.Includes
import dev.zacsweers.metro.Provides

@DependencyGraph(AppScope::class)
interface AppGraph : PluggableGraph {
    val processors: Set<Processor<*>>

    @DependencyGraph.Factory
    interface Factory {
        fun create(@Provides context: Context): AppGraph
    }
}

@GraphExtension(PayingCustomerScope::class)
interface PayingCustomerGraph : PluggableGraph {
    val customerId: CustomerId
    val paymentTier: PaymentTier

    @ContributesTo(AppScope::class)
    interface Parent {
        val payingCustomerGraphFactory: Factory
    }

    @GraphExtension.Factory
    interface Factory {
        fun create(@Provides customerId: CustomerId): PayingCustomerGraph
    }
}

@GraphExtension(UserScope::class)
interface UserGraph : PluggableGraph {
    val inventory: Inventory

    @ContributesTo(AppScope::class)
    interface Parent {
        val userGraphFactory: Factory
    }

    @GraphExtension.Factory
    interface Factory {
        fun create(
            @Provides userId: String,
//            @Provides customerId: CustomerId?,
//            @Provides paymentTier: PaymentTier?
            @Includes payingCustomerGraph: PayingCustomerGraph?
        ): UserGraph
    }
}
