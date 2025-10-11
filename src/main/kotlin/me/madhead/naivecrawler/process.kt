package me.madhead.naivecrawler

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.channels.SendChannel
import kotlinx.coroutines.withContext
import org.jsoup.Jsoup

suspend fun process(
    links: ReceiveChannel<Link>,
    discover: SendChannel<Link>,
) {
    for (link in links) {
        log("Processing $link")

        try {
            val document = withContext(Dispatchers.IO) {
                Jsoup.connect(link).get()
            }

            document.links().forEach { discoveredLink ->
                log("Suggesting $discoveredLink")
                discover.send(discoveredLink)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
