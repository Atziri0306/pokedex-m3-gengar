package com.example.a3ra

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import com.example.a3ra.data.local.PokemonCacheManager
import com.example.a3ra.data.remote.PokeApiService
import com.example.a3ra.data.repository.PokemonRepository
import com.example.a3ra.ui.screens.PokedexHomeScreen
import com.example.a3ra.ui.theme._3RATheme
import com.example.a3ra.viewmodel.PokemonViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            _3RATheme {
                val cacheManager = remember { PokemonCacheManager(this) }
                val repository = remember { PokemonRepository(cacheManager) }
                val viewModel = remember { PokemonViewModel(repository) }
                val apiService = remember { PokeApiService() }
                val uiState by viewModel.uiState.collectAsState()

                PokedexHomeScreen(
                    uiState = uiState,
                    onSearchChange = viewModel::onSearchChange,
                    onTypeSelected = viewModel::onTypeSelected,
                    onRegionSelected = viewModel::onRegionSelected,
                    onToggleFavoritesOnly = viewModel::toggleFavoritesOnly,
                    onToggleLayout = viewModel::toggleLayoutMode,
                    onRefresh = { viewModel.refreshFromServer { apiService.fetchGen1WithGengarFirst(20) } },
                    onClearFilters = viewModel::clearFilters,
                    onOpenDetail = viewModel::openDetail,
                    onCloseDetail = viewModel::closeDetail,
                    onToggleFavorite = viewModel::toggleFavorite
                )
            }
        }
    }
}
