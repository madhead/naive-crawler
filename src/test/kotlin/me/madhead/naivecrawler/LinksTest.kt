package me.madhead.naivecrawler

import java.io.BufferedReader
import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments.argumentSet
import org.junit.jupiter.params.provider.MethodSource

class LinksTest {
    @MethodSource("linksTestData")
    @ParameterizedTest
    fun links(
        page: Document,
        expectedLinks: Set<Link>,
    ) {
        assertEquals(expectedLinks, page.links())
    }

    companion object {
        @JvmStatic
        fun linksTestData() = iterator {
            fun <T> load(name: String, block: BufferedReader.() -> T): T =
                {}::class.java.getResourceAsStream(name)!!.bufferedReader().use { block(it) }

            listOf(
                "empty",
                "no body",
                "no links",
                "link with no href",
                "single link",
                "nested link",
                "multiple links",
                "abs",
            ).forEach { name ->
                yield(
                    argumentSet(
                        name,
                        load("links/$name.html") { readText() }.let { Jsoup.parse(it) },
                        load("links/$name.links") { this.lines().filter { line -> !line.isNullOrBlank() }.toList() }.toSet(),
                    )
                )
            }
        }
    }
}
