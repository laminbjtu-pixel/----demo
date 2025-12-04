package com.example.myapplication.network

import android.content.Context
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody

class LocalJsonInterceptor(private val context: Context) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val url = request.url.toString()  // 新版 OkHttp 正确写法

        val fileName = when {
            url.endsWith("feed_a.json") -> "feed_a.json"
            url.endsWith("feed_b.json") -> "feed_b.json"
            else -> null
        }

        return if (fileName != null) {
            val json = context.assets.open(fileName).bufferedReader().use { it.readText() }

            Response.Builder()
                .request(request)
                .protocol(okhttp3.Protocol.HTTP_1_1)
                .code(200)
                .message("OK")
                .body(json.toResponseBody("application/json".toMediaType()))
                .build()

        } else {
            chain.proceed(request)
        }
    }
}
