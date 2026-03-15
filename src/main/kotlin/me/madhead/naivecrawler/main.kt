package me.madhead.naivecrawler

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import java.util.concurrent.atomic.AtomicInteger

const val domain = "madhead.me"
const val processors = 3

suspend fun main() = coroutineScope {
    val links = Channel<Link>(capacity = Channel.UNLIMITED)
    val processor = Channel<Link>()
    val pending = AtomicInteger(1)

    launch {
        filter(domain, links, processor, pending)
    }
    repeat(processors) {
        launch {
            process(processor, links, pending)
        }
    }

    links.send("https://madhead.me/")
}
