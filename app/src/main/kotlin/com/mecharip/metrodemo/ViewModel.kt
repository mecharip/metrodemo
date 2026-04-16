package com.mecharip.metrodemo

import dev.zacsweers.metro.DefaultBinding
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow


interface ViewModel<S, E> {
    val state: StateFlow<S>
    val events: Flow<E>
}

@DefaultBinding<ViewModel<*, *>>
abstract class BaseViewModel<S, E>(initialState: S) : ViewModel<S, E> {
    protected val _state = MutableStateFlow(initialState)
    override val state: StateFlow<S> get() = _state

    protected val _events = Channel<E>()
    override val events: Flow<E> = _events.receiveAsFlow()
}
