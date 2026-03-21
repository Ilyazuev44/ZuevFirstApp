package com.example.zuevfirstapp.repository

import androidx.lifecycle.LiveData
import com.example.zuevfirstapp.dto.Post

interface PostRepository {
    fun getAll(): LiveData<List<Post>>
    fun likeById(id: Long)
    fun shareById(id: Long)
    fun increaseViews(id: Long)
}

