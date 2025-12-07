package com.example.gamestore.model
import java.io.Serializable

data class Jogos(
    val id: String,
    val nome: String,
    val descricao: String,
    val capaRes: Int,
    val itens: List<ItemLoja>
) : Serializable
