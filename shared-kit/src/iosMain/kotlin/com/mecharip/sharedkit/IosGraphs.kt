package com.mecharip.sharedkit

import com.mecharip.base.PluggableGraph
import com.mecharip.base.UserScope
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.GraphExtension
import dev.zacsweers.metro.Provides

@DependencyGraph(AppScope::class)
interface IosAppGraph : PluggableGraph {
    @DependencyGraph.Factory
    interface Factory {
        fun create(): IosAppGraph
    }
}

@GraphExtension(UserScope::class)
interface IosUserGraph : PluggableGraph {
    @ContributesTo(AppScope::class)
    interface Parent {
        val iosUserGraphFactory: Factory
    }

    @GraphExtension.Factory
    interface Factory {
        fun create(@Provides userId: String): IosUserGraph
    }
}
