package com.example.myapplication.repository

import com.example.myapplication.model.FeedResponseItem
import com.example.myapplication.network.NetworkModule
import java.io.IOException
class FeedRepository {

    private val api = NetworkModule.api

    suspend fun getFeedA(): List<FeedResponseItem> {
        if (!NetworkModule.isNetworkAvailable()) {
            // 这里故意模拟“断网”错误
            throw IOException("当前无网络连接，请检查网络后重试")
        }
        return api.getFeedA()
    }

    suspend fun getFeedB(): List<FeedResponseItem> {
        if (!NetworkModule.isNetworkAvailable()) {
            throw IOException("当前无网络连接，请检查网络后重试")
        }
        return api.getFeedB()
    }
}