package com.example.myapplication.data

import androidx.compose.ui.graphics.Color
import com.example.myapplication.model.Article

val articles: List<Article> = listOf(

    Article(
        author = "Daniel Rivas",
        title = "Como empezar a correr sin abandonar en el intento",
        excerpt = "Consejos faciles para mejorar tu resistencia poco a poco",
        minutes = 5,
        date = "5 ago",
        avatarColor = Color(0xFF81B4D4),
        thumbnailColor = Color(0xFFB7D5E5),
        isAuthorFollowed = true,
        isFeatured = false
    ),

    Article(
        author = "Andres Lucas",
        title = "La importancia de descansar después de entrenar",
        excerpt = "El descanso también forma parte de una buena rutina de ejercicio.",
        minutes = 8,
        date = "4 ago",
        avatarColor = Color(0xFFE6A57E),
        thumbnailColor = Color(0xFFF1C5A9),
        isAuthorFollowed = false,
        isFeatured = true
    ),

    Article(
        author = "Pepe el pollo",
        title = "Tres hábitos para tener una vida más saludable",
        excerpt = "Pequeños cambios diarios pueden ayudarte a sentirte mejor.",
        minutes = 3,
        date = "3 ago",
        avatarColor = Color(0xFF9CC69B),
        thumbnailColor = Color(0xFFC2DDBF),
        isAuthorFollowed = true,
        isFeatured = true
    )
)