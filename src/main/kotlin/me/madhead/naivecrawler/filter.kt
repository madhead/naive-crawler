package me.madhead.naivecrawler

import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.channels.SendChannel

suspend fun filter(
    domain: String,
    links: ReceiveChannel<Link>,
    processor: SendChannel<Link>,
) {
    val visited = mutableSetOf<Link>()

    for (link in links) {
        if (link in visited) {
            log("Skipping $link, as it's already visited")
            continue
        }
        if (!(link isSameDomainAs domain)) {
            log("Skipping $link, as it's on a different domain")
            continue
        }

        log("Accepted $link")

        processor.send(link)

        visited += link
    }
}
