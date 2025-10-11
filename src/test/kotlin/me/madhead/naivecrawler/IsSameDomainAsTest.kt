package me.madhead.naivecrawler

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class IsSameDomainAsTest {
    @Suppress("HttpUrlsUsage")
    @ParameterizedTest(name = "{0} is the same domain as {1}")
    @CsvSource(
        value = [
            "http://google.com, google.com, true",
            "https://google.com, google.com, true",
            "https://google.com, GoOgLe.cOm, true",
            "https://subdomain.google.com, GOOGLE.COM, true",
            "https://gmail.com, google.com, false",
            "https://subdomain.example.com, google.com, false",
        ]
    )
    fun isSameDomain(
        link: Link,
        domain: String,
        expected: Boolean,
    ) {
        assertEquals(expected, link isSameDomainAs domain)
    }
}
