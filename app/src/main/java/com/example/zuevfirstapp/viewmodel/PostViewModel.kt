package com.example.zuevfirstapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.zuevfirstapp.dto.Post
import com.example.zuevfirstapp.repository.PostRepository
import com.example.zuevfirstapp.repository.PostRepositoryInMemoryImpl

class PostViewModel : ViewModel() {

    // Создаем экземпляр репозитория
    private val repository: PostRepository = PostRepositoryInMemoryImpl()

    // Данные, доступные для наблюдения
    val data: LiveData<Post> = repository.get()

    // Методы для вызова из Activity
    fun like() = repository.like()
    fun share() = repository.share()
    fun increaseViews() = repository.increaseViews()
}
