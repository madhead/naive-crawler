package me.madhead.naivecrawler

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

const val domain = "localhost"
const val processors = 3

suspend fun main() = coroutineScope {
    val links = Channel<Link>(capacity = Channel.UNLIMITED)
    val processor = Channel<Link>()

    launch {
        filter(domain, links, processor)
    }
    repeat(processors) {
        launch {
            process(processor, links)
        }
    }
    TODO("killswitch")

    links.send("http://localhost:8080/")
}
