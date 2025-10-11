package me.madhead.naivecrawler

import java.net.URI

typealias Link = String

infix fun Link.isSameDomainAs(domain: String): Boolean {
    val uri = URI(this)
    val normalizedHost = uri.host?.lowercase() ?: return false
    val normalizedDomain = domain.lowercase()

    return normalizedHost == normalizedDomain || normalizedHost.endsWith(".$normalizedDomain")
}
