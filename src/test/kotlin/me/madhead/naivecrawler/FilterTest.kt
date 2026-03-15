package me.madhead.naivecrawler

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.util.concurrent.atomic.AtomicInteger

@ExperimentalCoroutinesApi
class FilterTest {
    @Test
    fun filter() = runTest {
        val domain = "example.com"
        val links = Channel<Link>(capacity = Channel.UNLIMITED)
        val processor = Channel<Link>(capacity = Channel.UNLIMITED)
        val pending = AtomicInteger(5)

        launch {
            filter(domain, links, processor, pending)
        }
        launch {
            links.send("https://example.com")
            links.send("https://subdomain.example.com")
            links.send("https://another.com")
            links.send("https://example.com")
            links.send("https://example.com/1")
        }

        assertEquals(processor.receive(), "https://example.com")
        assertEquals(processor.receive(), "https://subdomain.example.com")
        assertEquals(processor.receive(), "https://example.com/1")

        // Close links to unblock the filter coroutine (in production, process coroutines
        // would decrement pending and eventually trigger this close)
        links.close()
    }
}
