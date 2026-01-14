package com.mecharip.metrodemo

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.createDynamicGraphFactory
import com.mecharip.base.PluggableGraph
import kotlin.test.Test
import kotlin.test.assertNotNull

class ReproTest {
    @Test
    fun testFunction() {
        val appGraph = createDynamicGraphFactory<TestAppGraph.Factory>(TestBindings).create()
        val fooRepository = appGraph.fooRepository
        assertNotNull(appGraph)
    }
}

@DependencyGraph(AppScope::class)
interface TestAppGraph : PluggableGraph {
    val fooRepository: FooRepository

    @DependencyGraph.Factory
    interface Factory {
        fun create(): TestAppGraph
    }
}

@BindingContainer
object TestBindings {
    @Provides
    fun provideFooRepository(): FooRepository = TestFooRepository()
}

class TestFooRepository : FooRepository {
    override fun foo() {
    }
}