package com.example.tcgdex.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object SearchNavRoute : NavKey

@Serializable
data class DetailNavRoute(val cardId: String) : NavKey
