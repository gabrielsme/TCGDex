package com.example.tcgdex.data.repository

import com.example.tcgdex.data.remote.CardRemoteDataSource
import com.example.tcgdex.data.remote.NetworkResult
import com.example.tcgdex.model.CardBrief
import com.example.tcgdex.model.CardDetail

class CardRepository(
    private val remoteDataSource: CardRemoteDataSource,
) {

    suspend fun searchCards(name: String): NetworkResult<List<CardBrief>> {
        return remoteDataSource.searchCards(name)
    }

    suspend fun getCardDetail(id: String): NetworkResult<CardDetail> {
        return remoteDataSource.getCardDetail(id)
    }
}
