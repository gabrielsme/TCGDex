package com.example.tcgdex.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.tcgdex.ui.detail.DetailRoute
import com.example.tcgdex.ui.detail.DetailViewModel
import com.example.tcgdex.ui.search.SearchRoute
import com.example.tcgdex.ui.search.SearchViewModel
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(SearchNavRoute)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            entry<SearchNavRoute> {
                val viewModel = koinViewModel<SearchViewModel>()
                SearchRoute(
                    viewModel = viewModel,
                    onCardClick = { cardId -> backStack.add(DetailNavRoute(cardId)) },
                )
            }

            entry<DetailNavRoute> { key ->
                val viewModel = koinViewModel<DetailViewModel> { parametersOf(key.cardId) }
                DetailRoute(
                    viewModel = viewModel,
                    onBack = { backStack.removeLastOrNull() },
                )
            }
        },
    )
}
