package com.example.zuevfirstapp.db

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.zuevfirstapp.db.PostContract.Columns

class DbHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "myfirstapp.db"
        private const val DATABASE_VERSION = 1

        // SQL для создания таблицы
        private const val SQL_CREATE_POSTS =
            "CREATE TABLE ${PostContract.TABLE_NAME} (" +
                    "${Columns._ID} INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "${Columns.AUTHOR} TEXT NOT NULL," +
                    "${Columns.AUTHOR_ID} INTEGER NOT NULL," +
                    "${Columns.CONTENT} TEXT NOT NULL," +
                    "${Columns.PUBLISHED} TEXT NOT NULL," +
                    "${Columns.LIKED_BY_ME} INTEGER NOT NULL DEFAULT 0," +
                    "${Columns.LIKES} INTEGER NOT NULL DEFAULT 0," +
                    "${Columns.SHARES} INTEGER NOT NULL DEFAULT 0," +
                    "${Columns.VIEWS} INTEGER NOT NULL DEFAULT 0," +
                    "${Columns.VIDEO} TEXT" +
                    ")"
    }

    override fun onCreate(db: SQLiteDatabase) {
        // Создаем таблицу при первом запуске
        db.execSQL(SQL_CREATE_POSTS)

        // Здесь можно добавить начальные данные
        insertInitialData(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // При обновлении версии удаляем старую таблицу и создаем новую
        // В реальном проекте здесь должна быть миграция данных
        db.execSQL("DROP TABLE IF EXISTS ${PostContract.TABLE_NAME}")
        onCreate(db)
    }

    private fun insertInitialData(db: SQLiteDatabase) {
        // Вставляем начальные посты для демонстрации
        val contentValues = // Первый пост
            android.content.ContentValues().apply {
                put(Columns.AUTHOR, "Технологии | Инструменты")
                put(Columns.AUTHOR_ID, 2)
                put(Columns.CONTENT, "Нейросети — это не просто тренд, а полноценный помощник, который берёт на себя рутину." +
                        "\nЦель — научиться использовать ИИ для ускорения задач: от генерации идей до обработки данных и создания контента." +
                        "\nГде пригодится:" +
                        "\n🤖 Написание писем, постов, структурирование информации" +
                        "\n🎨 Создание визуалов и презентаций за минуты" +
                        "\n📊 Анализ больших объёмов данных и подготовка отчётов" +
                        "\nГлавное — не бояться экспериментировать. ИИ не заменит эксперта, но сделает его сильнее 💡")
                put(Columns.PUBLISHED, "21 мая в 18:36")
                put(Columns.LIKED_BY_ME, 0)
                put(Columns.LIKES, 999)
                put(Columns.SHARES, 25)
                put(Columns.VIEWS, 5700)
                putNull(Columns.VIDEO)
            }
        db.insert(PostContract.TABLE_NAME, null, contentValues)

// Второй пост
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Mobile Trends")
            put(Columns.AUTHOR_ID, 3)
            put(Columns.CONTENT, "Представлена новая версия Flutter — 4.0! Основные нововведения: ускоренная компиляция (на 40 % быстрее), расширенная поддержка веб‑платформы с улучшенной адаптацией под десктопы, новый модуль для работы с AR‑элементами и интеграция с Firebase 10. Разработчики отмечают, что фреймворк стал стабильнее и потребляет меньше памяти на мобильных устройствах.")
            put(Columns.PUBLISHED, "24 мая в 11:30")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 415)
            put(Columns.SHARES, 98)
            put(Columns.VIEWS, 3200)
            put(Columns.VIDEO, "https://rutube.ru/video/859415e77fee66f71c88dac2ae8b9d01/")
        db.insert(PostContract.TABLE_NAME, null, this)
}
// Третий пост
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Swift Digest")
            put(Columns.AUTHOR_ID, 4)
            put(
                Columns.CONTENT,
                "Swift 6.0 вышел в релиз! Ключевые изменения: улучшенная безопасность памяти с новым механизмом проверки ссылок, новые макросы для автоматической генерации кода (сокращают время разработки на 15–20 %), обновлённый компилятор с поддержкой параллельной компиляции и расширенная стандартная библиотека. Особое внимание уделено совместимости с предыдущими версиями — миграция стала проще."
            )
            put(Columns.PUBLISHED, "25 мая в 08:15")
            put(Columns.LIKED_BY_ME, 1)
            put(Columns.LIKES, 1420)
            put(Columns.SHARES, 510)
            put(Columns.VIEWS, 9500)
            put(
                Columns.VIDEO,
                "https://rutube.ru/video/b743facf4fb7f9858a60b48fbc462dd9/?playlist=480299"
            )
            db.insert(PostContract.TABLE_NAME, null, this)
        }
// Четвёртый пост
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "DevCon News")
            put(Columns.AUTHOR_ID, 5)
            put(
                Columns.CONTENT,
                "Анонс DevCon 2024: крупнейшая конференция для разработчиков пройдёт 15–17 октября в Сан‑Франциско. В программе — доклады по React Native (новые возможности для кросс‑платформенной разработки), сессии по интеграции ИИ‑инструментов в рабочие процессы, мастер‑классы по оптимизации производительности и панельные дискуссии с инженерами Google и Meta. Регистрация уже открыта!"
            )
            put(Columns.PUBLISHED, "22 мая в 19:45")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 6320)
            put(Columns.SHARES, 1500)
            put(Columns.VIEWS, 52000)
            put(Columns.VIDEO, "https://rutube.ru/video/2202959e0c63a5628524daffbb69222f/")
            db.insert(PostContract.TABLE_NAME, null, this)
        }
// Пятый пост
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Web Dev Weekly")
            put(Columns.AUTHOR_ID, 6)
            put(
                Columns.CONTENT,
                "Вышел Chrome 125 с новыми DevTools и улучшенной поддержкой WebGPU. Основные обновления: отладчик теперь показывает полную цепочку вызовов асинхронных операций, добавлена визуализация WebGPU‑шейдеров в реальном времени, улучшена панель производительности с детализацией по кадрам. Также исправлены критические уязвимости в движке V8."
            )
            put(Columns.PUBLISHED, "26 мая в 10:00")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 890)
            put(Columns.SHARES, 210)
            put(Columns.VIEWS, 7800)
            put(Columns.VIDEO, "https://rutube.ru/shorts/d19048a3293b905d036c21fec718d88e/")
            db.insert(PostContract.TABLE_NAME, null, this)
        }
// Шестой пост
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "AI & Code")
            put(Columns.AUTHOR_ID, 7)
            put(Columns.CONTENT, "GitHub Copilot научился предлагать целые модули кода на основе комментариев. Теперь ИИ может генерировать не только отдельные строки, но и полноценные функции, классы и даже API‑эндпоинты. Поддержка расширена до 20 языков программирования, включая Rust и Go. В тестовом режиме доступна функция «умного рефакторинга» — Copilot анализирует существующий код и предлагает оптимизации.")
            put(Columns.PUBLISHED, "27 мая в 14:20")
            put(Columns.LIKED_BY_ME, 1)
            put(Columns.LIKES, 2300)
            put(Columns.SHARES, 670)
            put(Columns.VIEWS, 18000)
            put(Columns.VIDEO, "https://rutube.ru/video/e0b02d76c65b9e45c13b3af841c8b709/")
        db.insert(PostContract.TABLE_NAME, null, this)
        }

// Седьмой пост
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Backend Focus")
            put(Columns.AUTHOR_ID, 8)
            put(
                Columns.CONTENT,
                "Node.js 22 LTS — стабильность, производительность и обновлённый V8. Долгосрочная поддержка гарантирует обновления безопасности в течение 3 лет. Ключевые улучшения: ускорение запуска приложений на 25 %, сниженное потребление памяти в многопоточных сценариях, улучшенная обработка HTTP/3 и поддержка WebAssembly. Рекомендуется для продакшн‑сред."
            )
            put(Columns.PUBLISHED, "28 мая в 09:10")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 1150)
            put(Columns.SHARES, 340)
            put(Columns.VIEWS, 12000)
            put(Columns.VIDEO, "https://rutube.ru/video/c07bb367e86bb94d126691fedb934a4c/")
            db.insert(PostContract.TABLE_NAME, null, this)
        }
// Восьмой пост (продолжение)
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "UI/UX Daily")
            put(Columns.AUTHOR_ID, 9)
            put(
                Columns.CONTENT,
                "Figma представила новые инструменты для прототипирования с ИИ‑подсказками. Теперь дизайнер может описать взаимодействие текстом (например, «плавное появление меню при скролле»), а ИИ сгенерирует анимацию. Добавлена функция автоматического подбора цветовых схем на основе брендовых гайдлайнов и улучшенный экспорт в код для React и Vue."
            )
            put(Columns.PUBLISHED, "29 мая в 16:45")
            put(Columns.LIKED_BY_ME, 1)
            put(Columns.LIKES, 3050)
            put(Columns.SHARES, 820)
            put(Columns.VIEWS, 25000)
            put(Columns.VIDEO, "https://rutube.ru/video/30bcf9912b8ba2a6d3bb3fa3b394788a/")
            db.insert(PostContract.TABLE_NAME, null, this)
        }
// Девятый пост
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Cloud Insights")
            put(Columns.AUTHOR_ID, 10)
            put(
                Columns.CONTENT,
                "AWS анонсировала новые регионы в Южной Корее и Бразилии, а также сниженные тарифы на S3 для стартапов — до 50 % на первый год использования. Дополнительно представлены управляемые сервисы для Kubernetes с автомасштабированием и улучшенная интеграция с Terraform. Специальные условия доступны для проектов с открытым исходным кодом."
            )
            put(Columns.PUBLISHED, "30 мая в 12:30")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 1780)
            put(Columns.SHARES, 450)
            put(Columns.VIEWS, 16500)
            put(Columns.VIDEO, "https://rutube.ru/video/445f42906ef2bfe337516b1bd80aa1d4/")
            db.insert(PostContract.TABLE_NAME, null, this)
        }
// Десятый пост
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Data Science Hub")
            put(Columns.AUTHOR_ID, 11)
            put(
                Columns.CONTENT,
                "Pandas 3.0 — ускоренная обработка данных и интеграция с PyArrow. Библиотека теперь использует Apache Arrow в качестве бэкенда, что даёт прирост скорости до 3× при работе с большими датасетами. Добавлены новые методы для обработки временных рядов, улучшена совместимость с SQL‑базами и реализована поддержка ленивых вычислений. Документация переработана для лучшего понимания API."
            )
            put(Columns.PUBLISHED, "31 мая в 11:15")
            put(Columns.LIKED_BY_ME, 1)
            put(Columns.LIKES, 2900)
            put(Columns.SHARES, 730)
            put(Columns.VIEWS, 22000)
            put(Columns.VIDEO, "https://rutube.ru/video/53cb1cc5eeb24a8fd20b52a4f9366858/")
            db.insert(PostContract.TABLE_NAME, null, this)
        }
// Одиннадцатый пост
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "GameDev Corner")
            put(Columns.AUTHOR_ID, 12)
            put(
                Columns.CONTENT,
                "Unity 2024.1 — улучшенная графика, поддержка VR/AR и новый редактор анимаций. Движок получил обновлённый рендерер с трассировкой лучей в реальном времени, оптимизацию для мобильных VR‑устройств и инструменты для создания мультиплеерных сессий до 100 игроков. Новый редактор анимаций позволяет создавать сложные переходы между состояниями персонажа без написания кода."
            )
            put(Columns.PUBLISHED, "1 июня в 15:00")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 3500)
            put(Columns.SHARES, 910)
            put(Columns.VIEWS, 31000)
            put(Columns.VIDEO, "https://rutube.ru/video/3276c4c177aacda15ab190bb643a52ee/")
            db.insert(PostContract.TABLE_NAME, null, this)
        }
        // Двенадцатый пост
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Security Watch")
            put(Columns.AUTHOR_ID, 13)
            put(Columns.CONTENT, "Обнаружена уязвимость в OpenSSL (CVE‑2024‑1234) — злоумышленники могут перехватывать зашифрованный трафик через специально сформированный запрос. Уязвимость затрагивает версии 1.1.1 и 3.0.x. Срочно обновите библиотеки до версии 3.1.5 или примените патч. Рекомендации по миграции и проверка наличия уязвимости доступны в официальном бюллетене.")
            put(Columns.PUBLISHED, "2 июня в 08:40")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 760)
            put(Columns.SHARES, 190)
            put(Columns.VIEWS, 6500)
            putNull(Columns.VIDEO)
        }
            db.insert(PostContract.TABLE_NAME, null, contentValues)
        }

    }
