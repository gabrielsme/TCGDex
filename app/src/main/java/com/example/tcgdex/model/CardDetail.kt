package com.example.tcgdex.model

data class CardDetail(
    val id: String,
    val name: String,
    val localId: String,
    val image: String,
    val category: String?,
    val illustrator: String?,
    val rarity: String?,
    val hp: Int?,
    val types: List<String>,
    val evolveFrom: String?,
    val description: String?,
    val stage: String?,
    val retreat: Int?,
    val regulationMark: String?,
    val set: CardSet?,
    val attacks: List<Attack>,
    val weaknesses: List<Weakness>,
)

data class CardSet(
    val id: String,
    val name: String,
    val logo: String?,
    val symbol: String?,
)

data class Attack(
    val cost: List<String>,
    val name: String,
    val effect: String?,
    val damage: Int?,
)

data class Weakness(
    val type: String,
    val value: String,
)
