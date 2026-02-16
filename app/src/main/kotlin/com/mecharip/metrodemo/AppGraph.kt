package com.mecharip.metrodemo

import android.content.Context
import com.mecharip.base.FlowScope
import com.mecharip.base.Graph
import com.mecharip.base.Inventory
import com.mecharip.base.UserScope
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.GraphExtension
import dev.zacsweers.metro.Provides

@DependencyGraph(AppScope::class)
interface AppGraph : Graph {
    val processors: Set<Processor<*>>

    override val parent: Graph?
        get() = null

    @DependencyGraph.Factory
    interface Factory {
        fun create(@Provides context: Context): AppGraph
    }
}

@GraphExtension(UserScope::class)
interface UserGraph : Graph {
    val inventory: Inventory

    override val parent: AppGraph

    @ContributesTo(AppScope::class)
    interface Parent {
        val userGraphFactory: Factory
    }

    @GraphExtension.Factory
    interface Factory {
        fun create(@Provides userId: String): UserGraph
    }
}

@GraphExtension(FlowScope::class)
interface FlowGraph : Graph {
    override val parent: UserGraph

    @ContributesTo(UserGraph::class)
    interface Parent {
        val flowGraphFactory: Factory
    }

    @GraphExtension.Factory
    interface Factory {
        fun create(): FlowGraph
    }
}
