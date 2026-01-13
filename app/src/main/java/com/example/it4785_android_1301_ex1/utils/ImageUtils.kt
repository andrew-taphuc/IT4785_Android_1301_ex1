package com.example.it4785_android_1301_ex1.utils

object ImageUtils {
    private const val BASE_URL = "https://lebavui.io.vn/"
    
    fun getFullImageUrl(thumbnail: String): String {
        return if (thumbnail.startsWith("http://") || thumbnail.startsWith("https://")) {
            // Đã là URL đầy đủ
            thumbnail
        } else {
            // Ghép với base URL
            BASE_URL + thumbnail.removePrefix("/")
        }
    }
}

