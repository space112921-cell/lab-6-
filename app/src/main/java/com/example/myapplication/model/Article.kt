package com.example.myapplication.model
import androidx.compose.ui.graphics.Color

data class Article(
    val author: String,
    val title: String,
    val excerpt: String,
    val minutes : Int,
    val date: String,
    val avatarColor: Color,
    val thumbnailColor: Color,
    val isAuthorFollowed: Boolean,
    val isFeatured: Boolean
)
