package com.example.myapplication

import android.app.Application
import com.example.myapplication.network.NetworkModule

class MyApp : Application() {

    override fun onCreate() {
        super.onCreate()
        NetworkModule.init(this)   // 初始化 Context
    }
}
