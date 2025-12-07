package com.example.gamestore.model

import androidx.annotation.DrawableRes
import java.io.Serializable

data class ItemLoja(
    val id: String,
    val nome: String,
    val descricao: String,
    val preco: Double,
    @DrawableRes val imagemRes: Int
) : Serializable
