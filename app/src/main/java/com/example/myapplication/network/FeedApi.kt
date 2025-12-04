package com.example.myapplication.network

import com.example.myapplication.model.FeedResponseItem
import retrofit2.http.GET

interface FeedApi {

    @GET("feed_a.json")
    suspend fun getFeedA(): List<FeedResponseItem>

    @GET("feed_b.json")
    suspend fun getFeedB(): List<FeedResponseItem>
}