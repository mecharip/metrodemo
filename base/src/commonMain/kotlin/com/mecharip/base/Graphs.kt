package com.mecharip.base

import kotlin.reflect.KClass

object Graphs {
    private val _graphs = mutableListOf<Graph>()
    val allGraphs: List<Graph>
        get() = _graphs

    fun add(graph: Graph) {
        _graphs += graph
    }

    fun <T : Any> getOrNull(targetGraphClass: KClass<T>): T? {
        @Suppress("UNCHECKED_CAST")
        return _graphs.firstOrNull { targetGraphClass.isInstance(it) } as? T
    }

    inline fun <reified T : Any> getOrNull(): T? {
        return getOrNull(T::class)
    }
}
