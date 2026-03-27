package com.example.tcgdex.data.remote.dto

import com.example.tcgdex.model.CardBrief
import kotlinx.serialization.Serializable

@Serializable
data class CardBriefDto(
    val id: String,
    val localId: String,
    val name: String,
    val image: String? = null,
) {
    fun toDomain() = CardBrief(
        id = id,
        localId = localId,
        name = name,
        image = image ?: "",
    )
}
