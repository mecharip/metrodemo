package com.mecharip.metrodemo

import android.content.Context
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.GraphExtension
import dev.zacsweers.metro.Provides
import com.mecharip.base.PluggableGraph
import com.mecharip.base.UserScope

@DependencyGraph(AppScope::class)
interface AppGraph : PluggableGraph {
    @DependencyGraph.Factory
    interface Factory {
        fun create(@Provides context: Context): AppGraph
    }
}

@GraphExtension(UserScope::class)
interface UserGraph : PluggableGraph {
    @ContributesTo(AppScope::class)
    interface Parent {
        val userGraphFactory: Factory
    }

    @GraphExtension.Factory
    interface Factory {
        fun create(@Provides userId: String): UserGraph
    }
}