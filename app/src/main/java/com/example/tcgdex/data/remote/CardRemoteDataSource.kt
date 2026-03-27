package com.example.tcgdex.data.remote

import com.example.tcgdex.model.CardBrief
import com.example.tcgdex.model.CardDetail
import retrofit2.Response
import kotlin.coroutines.cancellation.CancellationException

class CardRemoteDataSource(
    private val apiService: TcgDexApiService,
) {

    suspend fun searchCards(name: String): NetworkResult<List<CardBrief>> {
        return safeApiCall(
            call = { apiService.searchCards(name) },
            transform = { dtos -> dtos.map { it.toDomain() } },
        )
    }

    suspend fun getCardDetail(id: String): NetworkResult<CardDetail> {
        return safeApiCall(
            call = { apiService.getCardDetail(id) },
            transform = { it.toDomain() },
        )
    }

    private inline fun <T, R> safeApiCall(
        call: () -> Response<T>,
        transform: (T) -> R,
    ): NetworkResult<R> {
        return try {
            val response = call()
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    NetworkResult.Success(transform(body))
                } else {
                    NetworkResult.Error(response.code(), "Empty response body")
                }
            } else {
                NetworkResult.Error(response.code(), response.errorBody()?.string())
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            NetworkResult.Exception(e)
        }
    }
}
