package com.example.myapplication.network

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object NetworkModule {

    private var appContext: Context? = null

    fun init(context: Context) {
        appContext = context.applicationContext
    }

    // 提供一个全局网络检测方法
    fun isNetworkAvailable(): Boolean {
        val context = appContext ?: return false
        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

        val network = cm.activeNetwork ?: return false
        val caps = cm.getNetworkCapabilities(network) ?: return false

        return caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                caps.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                caps.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)
    }
    // 在第一次使用 client 时才创建（且此时 appContext 一定不为空）
    private val client: OkHttpClient by lazy {
        val context = appContext
            ?: throw IllegalStateException("NetworkModule.init(context) must be called before using api")

        OkHttpClient.Builder()
            .addInterceptor(LocalJsonInterceptor(context))  // 此时 context 不再是 null
            .build()
    }

    val api: FeedApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://local.fake/") // 随意，但必须有
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FeedApi::class.java)
    }
}
