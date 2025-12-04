package com.example.myapplication.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.repository.FeedRepository
import com.example.myapplication.model.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class FeedViewModel(
    private val repository: FeedRepository = FeedRepository()
) : ViewModel() {

    private val _state = MutableLiveData<FeedViewState>(FeedViewState())

    val state: LiveData<FeedViewState> = _state

    // 用来控制 A/B 两组数据切换
    private var useA = true

    fun loadInitial() {
        loadData(forceToggle = false)
    }

    fun refresh() {
        // 下拉刷新切换数据源
        useA = !useA
        loadData(forceToggle = true)
    }

    private fun loadData(forceToggle: Boolean) {
        _state.value = _state.value?.copy(isLoading = true, error = null)

        viewModelScope.launch {
            try {
                // 网络请求在IO线程执行
                val rawList = withContext(Dispatchers.IO) {
                    if (useA) repository.getFeedA() else repository.getFeedB()
                }
                // 回归主线程，因为viewModelScope默认为main
                val displayItems = rawList.mapNotNull { it.toDisplayItem() }

                _state.value = FeedViewState(
                    isLoading = false,
                    items = displayItems,
                    error = null
                )

            } catch (e: Exception) {
                _state.value = _state.value?.copy(
                    isLoading = false,
                    error = e.message ?: "加载失败"
                )
            }
        }
    }

    fun removeItemAt(position: Int) {
        val current = _state.value ?: return
        if (position < 0 || position >= current.items.size) return
        val mutable = current.items.toMutableList()
        mutable.removeAt(position)
        _state.value = current.copy(items = mutable)
    }
}