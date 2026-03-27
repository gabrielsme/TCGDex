package com.example.tcgdex.di

import com.example.tcgdex.data.remote.CardRemoteDataSource
import com.example.tcgdex.data.repository.CardRepository
import org.koin.dsl.module

val dataModule = module {

    single { CardRemoteDataSource(get()) }

    single { CardRepository(get()) }
}
