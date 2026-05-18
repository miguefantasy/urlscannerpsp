package org.izv.mbd.urlscannerpsp.ui.repository

import java.net.HttpURLConnection
import java.net.URI

class Repository {
    fun httpGet(urlString: String): String {
        val url = URI.create(urlString).toURL()
        val connection = url.openConnection() as HttpURLConnection
        val response: String
        try {
            connection.requestMethod = "GET"
            connection.connectTimeout = 5000
            connection.readTimeout = 5000
            connection.setRequestProperty(
                "User-Agent",
                "Mozilla/5.0 (Android)"
            )
            response = connection.inputStream
                .bufferedReader()
                .use { it.readText() }
        } finally {
            connection.disconnect()
        }
        return response
    }
}