package me.madhead.naivecrawler

import org.jsoup.nodes.Document

fun Document.links(): Set<Link> {
    val links = select("a[href]")

    return links
        .mapNotNull { link ->
            link.attr("abs:href").takeUnless { it.isBlank() }
        }
        .toSet()
}
