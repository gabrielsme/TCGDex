package com.example.tcgdex.data.remote.dto

import com.example.tcgdex.model.Attack
import com.example.tcgdex.model.CardDetail
import com.example.tcgdex.model.CardSet
import com.example.tcgdex.model.Weakness
import kotlinx.serialization.Serializable

@Serializable
data class CardDetailDto(
    val id: String,
    val name: String,
    val localId: String,
    val image: String? = null,
    val category: String? = null,
    val illustrator: String? = null,
    val rarity: String? = null,
    val hp: Int? = null,
    val types: List<String> = emptyList(),
    val evolveFrom: String? = null,
    val description: String? = null,
    val stage: String? = null,
    val retreat: Int? = null,
    val regulationMark: String? = null,
    val set: SetDto? = null,
    val attacks: List<AttackDto> = emptyList(),
    val weaknesses: List<WeaknessDto> = emptyList(),
) {
    fun toDomain() = CardDetail(
        id = id,
        name = name,
        localId = localId,
        image = image ?: "",
        category = category,
        illustrator = illustrator,
        rarity = rarity,
        hp = hp,
        types = types,
        evolveFrom = evolveFrom,
        description = description,
        stage = stage,
        retreat = retreat,
        regulationMark = regulationMark,
        set = set?.toDomain(),
        attacks = attacks.map { it.toDomain() },
        weaknesses = weaknesses.map { it.toDomain() },
    )
}

@Serializable
data class SetDto(
    val id: String,
    val name: String,
    val logo: String? = null,
    val symbol: String? = null,
) {
    fun toDomain() = CardSet(
        id = id,
        name = name,
        logo = logo,
        symbol = symbol,
    )
}

@Serializable
data class AttackDto(
    val cost: List<String> = emptyList(),
    val name: String,
    val effect: String? = null,
    val damage: Int? = null,
) {
    fun toDomain() = Attack(
        cost = cost,
        name = name,
        effect = effect,
        damage = damage,
    )
}

@Serializable
data class WeaknessDto(
    val type: String,
    val value: String,
) {
    fun toDomain() = Weakness(
        type = type,
        value = value,
    )
}
