package com.mecharip.metrodemo

import android.content.Context
import com.mecharip.base.PluggableGraph
import com.mecharip.base.UserScope
import dev.zacsweers.metro.*

@DependencyGraph(AppScope::class)
interface AppGraph : PluggableGraph {
    val processors: Set<Processor<*>>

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