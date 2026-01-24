package com.mecharip.metrodemo

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoSet
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.IntoSet
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.binding

typealias AnyProcessor = Processor<*>

sealed class Message {
    data class TextMessage(val text: String) : Message()
    data class ImageMessage(val url: String) : Message()
}

interface Processor<T : Message> {
    fun process(message: T)
}

@Inject
@ContributesIntoSet(AppScope::class, binding<AnyProcessor>())
class TextMessageProcessor : Processor<Message.TextMessage> {
    override fun process(message: Message.TextMessage) {
    }
}

//@Inject
//@ContributesIntoSet(AppScope::class, binding<Processor<*>>())
class ImageMessageProcessor : Processor<Message.ImageMessage> {
    override fun process(message: Message.ImageMessage) {
    }
}

@ContributesTo(AppScope::class)
interface ImageMessageProcessorBinding {
    @Provides
    @IntoSet
    fun imageMessageProcessor(): AnyProcessor {
        return ImageMessageProcessor()
    }
}
