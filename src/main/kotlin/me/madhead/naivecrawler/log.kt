package me.madhead.naivecrawler

fun log(message: String) {
    println("[${Thread.currentThread().name}]: $message")
}
