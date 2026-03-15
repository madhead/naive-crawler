package me.madhead.naivecrawler

import java.util.concurrent.atomic.AtomicInteger
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.SendChannel

suspend fun filter(
    domain: String,
    links: Channel<Link>,
    processor: SendChannel<Link>,
    pending: AtomicInteger,
) {
    val visited = mutableSetOf<Link>()

    for (link in links) {
        if (link in visited) {
            log("Skipping $link, as it's already visited")
            if (pending.decrementAndGet() == 0) {
                links.close()
            }
            continue
        }
        if (!(link isSameDomainAs domain)) {
            log("Skipping $link, as it's on a different domain")
            if (pending.decrementAndGet() == 0) {
                links.close()
            }
            continue
        }

        log("Accepted $link")

        processor.send(link)

        visited += link
    }

    processor.close()
}
