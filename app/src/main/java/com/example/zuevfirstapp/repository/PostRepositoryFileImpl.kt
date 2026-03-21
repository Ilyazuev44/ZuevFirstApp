package com.example.zuevfirstapp.repository

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.example.zuevfirstapp.dto.Post
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PostRepositoryFileImpl(
    private val context: Context
) : PostRepository {

    private val gson = Gson()
    private val filename = "posts.json"

    // Тип для десериализации списка постов
    private val type = object : TypeToken<List<Post>>() {}.type

    // Счетчик для генерации ID
    private var nextId = 1L

    // Текущий пользователь
    private val currentUserId = 1L
    private val currentUserName = "Я"

    // Данные в памяти
    private var posts = emptyList<Post>()
    private val _data = MutableLiveData(posts)

    init {
        // При создании репозитория пытаемся загрузить данные из файла
        loadData()
    }

    override fun getAll(): LiveData<List<Post>> = _data

    override fun likeById(id: Long) {
        posts = posts.map { post ->
            if (post.id == id) {
                post.copy(
                    likedByMe = !post.likedByMe,
                    likes = if (post.likedByMe) post.likes - 1 else post.likes + 1
                )
            } else {
                post
            }
        }
        _data.value = posts
        saveData()
    }

    override fun shareById(id: Long) {
        posts = posts.map { post ->
            if (post.id == id) {
                post.copy(shares = post.shares + 1)
            } else {
                post
            }
        }
        _data.value = posts
        saveData()
    }

    override fun increaseViews(id: Long) {
        posts = posts.map { post ->
            if (post.id == id) {
                post.copy(views = post.views + 1)
            } else {
                post
            }
        }
        _data.value = posts
        saveData()
    }

    override fun save(post: Post): Post {
        posts = if (post.id == 0L) {
            // Создание нового поста
            val newPost = post.copy(
                id = generateNextId(),
                author = currentUserName,
                authorId = currentUserId,
                published = formatDate(Date()),
                likedByMe = false,
                likes = 0,
                shares = 0,
                views = 0
            )
            listOf(newPost) + posts
        } else {
            // Обновление существующего поста
            posts.map { existingPost ->
                if (existingPost.id == post.id) {
                    existingPost.copy(content = post.content)
                } else {
                    existingPost
                }
            }
        }
        _data.value = posts
        saveData()
        return TODO("Provide the return value")
    }

    override fun removeById(id: Long) {
        posts = posts.filter { it.id != id }
        _data.value = posts
        saveData()
    }


    private fun loadData() {
        val file = getPostsFile()
        if (!file.exists()) {
            // Если файла нет, создаем начальные данные
            createInitialData()
            saveData()
            return
        }

        try {
            context.openFileInput(filename).bufferedReader().use { reader ->
                val loadedPosts: List<Post> = gson.fromJson(reader, type)
                if (loadedPosts.isNotEmpty()) {
                    posts = loadedPosts
                    // Вычисляем следующий ID на основе максимального существующего
                    nextId = (posts.maxOfOrNull { it.id } ?: 0) + 1
                    _data.value = posts
                } else {
                    createInitialData()
                    saveData()
                }
            }
        } catch (e: Exception) {
            // В случае ошибки создаем начальные данные
            e.printStackTrace()
            createInitialData()
            saveData()
        }
    }


    private fun saveData() {
        try {
            context.openFileOutput(filename, Context.MODE_PRIVATE).bufferedWriter().use { writer ->
                gson.toJson(posts, writer)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


    private fun getPostsFile(): File = context.filesDir.resolve(filename)


    private fun createInitialData() {
        posts = listOf(
            Post(
                id = 1,
                author = "Технологии | Инструменты",
                authorId = 2,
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
                views = 5700,
                video = null
            ),
            Post(
                id = 2,
                author = "Mobile Trends",
                authorId = 3,
                content = "Представлена новая версия Flutter — 4.0! Основные нововведения: ускоренная компиляция (на 40 % быстрее), расширенная поддержка веб‑платформы с улучшенной адаптацией под десктопы, новый модуль для работы с AR‑элементами и интеграция с Firebase 10. Разработчики отмечают, что фреймворк стал стабильнее и потребляет меньше памяти на мобильных устройствах.",
                published = "24 мая в 11:30",
                likedByMe = false,
                likes = 415,
                shares = 98,
                views = 3200,
                video = "https://rutube.ru/video/859415e77fee66f71c88dac2ae8b9d01/"
            ),
            Post(
                id = 3,
                authorId = 4,
                author = "Swift Digest",
                content = "Swift 6.0 вышел в релиз! Ключевые изменения: улучшенная безопасность памяти с новым механизмом проверки ссылок, новые макросы для автоматической генерации кода (сокращают время разработки на 15–20 %), обновлённый компилятор с поддержкой параллельной компиляции и расширенная стандартная библиотека. Особое внимание уделено совместимости с предыдущими версиями — миграция стала проще.",
                published = "25 мая в 08:15",
                likedByMe = true,
                likes = 1420,
                shares = 510,
                views = 9500,
                video = "https://rutube.ru/video/b743facf4fb7f9858a60b48fbc462dd9/?playlist=480299"
            ),
            Post(
                id = 4,
                authorId = 5,
                author = "DevCon News",
                content = "Анонс DevCon 2024: крупнейшая конференция для разработчиков пройдёт 15–17 октября в Сан‑Франциско. В программе — доклады по React Native (новые возможности для кросс‑платформенной разработки), сессии по интеграции ИИ‑инструментов в рабочие процессы, мастер‑классы по оптимизации производительности и панельные дискуссии с инженерами Google и Meta. Регистрация уже открыта!",
                published = "22 мая в 19:45",
                likedByMe = false,
                likes = 6320,
                shares = 1500,
                views = 52000,
                video = "https://rutube.ru/video/2202959e0c63a5628524daffbb69222f/"
            ),
            Post(
                id = 5,
                authorId = 6,
                author = "Web Dev Weekly",
                content = "Вышел Chrome 125 с новыми DevTools и улучшенной поддержкой WebGPU. Основные обновления: отладчик теперь показывает полную цепочку вызовов асинхронных операций, добавлена визуализация WebGPU‑шейдеров в реальном времени, улучшена панель производительности с детализацией по кадрам. Также исправлены критические уязвимости в движке V8.",
                published = "26 мая в 10:00",
                likedByMe = false,
                likes = 890,
                shares = 210,
                views = 7800,
                video = "https://rutube.ru/shorts/d19048a3293b905d036c21fec718d88e/"
            ),
            Post(
                id = 6,
                authorId = 7,
                author = "AI & Code",
                content = "GitHub Copilot научился предлагать целые модули кода на основе комментариев. Теперь ИИ может генерировать не только отдельные строки, но и полноценные функции, классы и даже API‑эндпоинты. Поддержка расширена до 20 языков программирования, включая Rust и Go. В тестовом режиме доступна функция «умного рефакторинга» — Copilot анализирует существующий код и предлагает оптимизации.",
                published = "27 мая в 14:20",
                likedByMe = true,
                likes = 2300,
                shares = 670,
                views = 18000,
                video = "https://rutube.ru/video/e0b02d76c65b9e45c13b3af841c8b709/"
            ),
            Post(
                id = 7,
                authorId = 8,
                author = "Backend Focus",
                content = "Node.js 22 LTS — стабильность, производительность и обновлённый V8. Долгосрочная поддержка гарантирует обновления безопасности в течение 3 лет. Ключевые улучшения: ускорение запуска приложений на 25 %, сниженное потребление памяти в многопоточных сценариях, улучшенная обработка HTTP/3 и поддержка WebAssembly. Рекомендуется для продакшн‑сред.",
                published = "28 мая в 09:10",
                likedByMe = false,
                likes = 1150,
                shares = 340,
                views = 12000,
                video = "https://rutube.ru/video/c07bb367e86bb94d126691fedb934a4c/"
            ),
            Post(
                id = 8,
                authorId = 9,
                author = "UI/UX Daily",
                content = "Figma представила новые инструменты для прототипирования с ИИ‑подсказками. Теперь дизайнер может описать взаимодействие текстом (например, «плавное появление меню при скролле»), а ИИ сгенерирует анимацию. Добавлена функция автоматического подбора цветовых схем на основе брендовых гайдлайнов и улучшенный экспорт в код для React и Vue.",
                published = "29 мая в 16:45",
                likedByMe = true,
                likes = 3050,
                shares = 820,
                views = 25000,
                video = "https://rutube.ru/video/30bcf9912b8ba2a6d3bb3fa3b394788a/"
            ),
            Post(
                id = 9,
                authorId = 10,
                author = "Cloud Insights",
                content = "AWS анонсировала новые регионы в Южной Корее и Бразилии, а также сниженные тарифы на S3 для стартапов — до 50 % на первый год использования. Дополнительно представлены управляемые сервисы для Kubernetes с автомасштабированием и улучшенная интеграция с Terraform. Специальные условия доступны для проектов с открытым исходным кодом.",
                published = "30 мая в 12:30",
                likedByMe = false,
                likes = 1780,
                shares = 450,
                views = 16500,
                video = "https://rutube.ru/video/445f42906ef2bfe337516b1bd80aa1d4/"
            ),
            Post(
                id = 10,
                authorId = 11,
                author = "Data Science Hub",
                content = "Pandas 3.0 — ускоренная обработка данных и интеграция с PyArrow. Библиотека теперь использует Apache Arrow в качестве бэкенда, что даёт прирост скорости до 3× при работе с большими датасетами. Добавлены новые методы для обработки временных рядов, улучшена совместимость с SQL‑базами и реализована поддержка ленивых вычислений. Документация переработана для лучшего понимания API.",
                published = "31 мая в 11:15",
                likedByMe = true,
                likes = 2900,
                shares = 730,
                views = 22000,
                video = "https://rutube.ru/video/53cb1cc5eeb24a8fd20b52a4f9366858/"
            ),
            Post(
                id = 11,
                author = "GameDev Corner",
                content = "Unity 2024.1 — улучшенная графика, поддержка VR/AR и новый редактор анимаций. Движок получил обновлённый рендерер с трассировкой лучей в реальном времени, оптимизацию для мобильных VR‑устройств и инструменты для создания мультиплеерных сессий до 100 игроков. Новый редактор анимаций позволяет создавать сложные переходы между состояниями персонажа без написания кода.",
                published = "1 июня в 15:00",
                likedByMe = false,
                likes = 3500,
                shares = 910,
                views = 31000,
                video = "https://rutube.ru/video/3276c4c177aacda15ab190bb643a52ee/"
            ),
            Post(
                id = 12,
                authorId = 13,
                author = "Security Watch",
                content = "Обнаружена уязвимость в OpenSSL (CVE‑2024‑1234) — злоумышленники могут перехватывать зашифрованный трафик через специально сформированный запрос. Уязвимость затрагивает версии 1.1.1 и 3.0.x. Срочно обновите библиотеки до версии 3.1.5 или примените патч. Рекомендации по миграции и проверка наличия уязвимости доступны в официальном бюллетене.",
                published = "2 июня в 08:40",
                likedByMe = false,
                likes = 760,
                shares = 190,
                views = 6500,
                video = null
            )
        )
        _data.value = posts
    }


    private fun generateNextId(): Long = nextId++


    private fun formatDate(date: Date): String {
        val format = SimpleDateFormat("d MMM в HH:mm", Locale("ru"))
        return format.format(date)
    }
}
