package com.example.tcgdex.di

import com.example.tcgdex.data.remote.CardRemoteDataSource
import com.example.tcgdex.data.repository.CardRepository
import com.example.tcgdex.ui.detail.DetailViewModel
import com.example.tcgdex.ui.search.SearchViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val dataModule = module {

    single { CardRemoteDataSource(get()) }

    single { CardRepository(get()) }

    viewModel { SearchViewModel(get()) }

    viewModel { params -> DetailViewModel(cardId = params.get(), cardRepository = get()) }
}
