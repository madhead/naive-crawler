package me.madhead.naivecrawler

import java.util.concurrent.atomic.AtomicInteger
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.withContext
import org.jsoup.Jsoup

suspend fun process(
    links: ReceiveChannel<Link>,
    discover: Channel<Link>,
    pending: AtomicInteger,
) {
    for (link in links) {
        log("Processing $link")

        try {
            val document = withContext(Dispatchers.IO) {
                Jsoup.connect(link).get()
            }

            document.links().forEach { discoveredLink ->
                log("Suggesting $discoveredLink")
                pending.incrementAndGet()
                discover.send(discoveredLink)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        if (pending.decrementAndGet() == 0) {
            discover.close()
        }
    }
}
