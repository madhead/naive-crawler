package me.madhead.naivecrawler

import com.sun.net.httpserver.SimpleFileServer
import java.net.InetSocketAddress
import java.nio.file.Paths

fun main() {
    SimpleFileServer
        .createFileServer(
            InetSocketAddress(8080),
            Paths.get({}::class.java.getResource("TestServer")!!.toURI()),
            SimpleFileServer.OutputLevel.NONE
        )
        .start()
}
