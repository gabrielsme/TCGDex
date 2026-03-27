package com.example.tcgdex.data.remote

import com.example.tcgdex.data.remote.dto.CardBriefDto
import com.example.tcgdex.data.remote.dto.CardDetailDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TcgDexApiService {

    @GET("en/cards")
    suspend fun searchCards(@Query("name") name: String): Response<List<CardBriefDto>>

    @GET("en/cards/{id}")
    suspend fun getCardDetail(@Path("id") id: String): Response<CardDetailDto>
}
