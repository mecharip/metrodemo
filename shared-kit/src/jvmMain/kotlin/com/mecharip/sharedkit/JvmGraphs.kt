package com.mecharip.sharedkit

import com.mecharip.base.PluggableGraph
import com.mecharip.base.UserScope
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.GraphExtension
import dev.zacsweers.metro.Provides

@DependencyGraph(AppScope::class)
interface JvmAppGraph : PluggableGraph {
    @DependencyGraph.Factory
    interface Factory {
        fun create(): JvmAppGraph
    }
}

@GraphExtension(UserScope::class)
interface JvmUserGraph : PluggableGraph {
    @ContributesTo(AppScope::class)
    interface Parent {
        val jvmUserGraphFactory: Factory
    }

    @GraphExtension.Factory
    interface Factory {
        fun create(@Provides userId: String): JvmUserGraph
    }
}
