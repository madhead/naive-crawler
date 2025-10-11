package me.madhead.naivecrawler

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

@ExperimentalCoroutinesApi
class FilterTest {
    @Test
    fun filter() = runTest {
        val domain = "example.com"
        val links = Channel<Link>(capacity = Channel.UNLIMITED)
        val processor = Channel<Link>(capacity = Channel.UNLIMITED)

        launch {
            filter(domain, links, processor)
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
        assertTrue(links.isEmpty)
        assertTrue(processor.isEmpty)

        links.close()
        processor.close()
    }
}
