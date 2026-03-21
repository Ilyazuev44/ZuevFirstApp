package com.example.zuevfirstapp.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.zuevfirstapp.dto.Post

class PostRepositoryInMemoryImpl : PostRepository {

    // Исходные данные
    private var post = Post(
        id = 1,
        author = "Технологии | Инструменты",
        content = "Нейросети — это не просто тренд, а полноценный помощник, который берет на себя рутину." +
                "\nЦель — научиться использовать ИИ для ускорения задач: от генерации идей до обработки данных и создания контента." +
                "\nГде пригодится:" +
                "\n🤖 Написание писем, постов, структурирование информации" +
                "\n🎨 Создание визуалов и презентаций за минуты" +
                "\n📊 Анализ больших объёмов данных и подготовка отчётов" +
                "\nГлавное — не бояться экспериментировать. ИИ не заменит эксперта, но сделает его сильнее 💡",
        published = "21 мая в 18:36",
        likedByMe = false,
        likes = 999,
        shares = 25,
        views = 5700
    )

    // MutableLiveData, который можно изменять
    private val _data = MutableLiveData(post)

    // Внешний доступ только для чтения (LiveData, а не MutableLiveData)
    override fun get(): LiveData<Post> = _data

    override fun like() {
        // Меняем состояние лайка на противоположное
        post = post.copy(
            likedByMe = !post.likedByMe,
            likes = if (post.likedByMe) post.likes - 1 else post.likes + 1
        )
        // Оповещаем подписчиков об изменении
        _data.value = post
    }

    override fun share() {
        post = post.copy(
            shares = post.shares + 1
        )
        _data.value = post
    }

    override fun increaseViews() {
        // Можно будет реализовать позже
        post = post.copy(
            views = post.views + 1
        )
        _data.value = post
    }
}
