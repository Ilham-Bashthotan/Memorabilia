package com.ilhamzale.memorabilia.ui.items

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ilhamzale.memorabilia.data.repository.AuthRepository
import com.ilhamzale.memorabilia.data.repository.InventoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ItemsViewModel(
    private val inventoryRepository: InventoryRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ItemsUiState())
    val uiState: StateFlow<ItemsUiState> = _uiState.asStateFlow()

    init {
        loadItems()
    }

    fun loadItems() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            try {
                val currentUser = authRepository.getCurrentUser()
                Log.d("ItemsViewModel", "Current user: ${currentUser?.uid ?: "null"}")
                
                if (currentUser == null) {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = "Silakan login terlebih dahulu"
                        )
                    }
                    return@launch
                }
                
                val items = inventoryRepository.getAllItems(currentUser.uid)
                Log.d("ItemsViewModel", "Loaded ${items.size} items")
                
                val categories = items.map { it.idKategori }.distinct()
                
                _uiState.update { state ->
                    val filtered = filterItems(items, state.searchQuery, state.selectedCategory)
                    state.copy(
                        isLoading = false,
                        items = items,
                        filteredItems = filtered,
                        categories = categories
                    )
                }
            } catch (e: Exception) {
                Log.e("ItemsViewModel", "Error loading items: ${e.message}", e)
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Terjadi kesalahan"
                    )
                }
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.update { state ->
            val filtered = filterItems(state.items, query, state.selectedCategory)
            state.copy(searchQuery = query, filteredItems = filtered)
        }
    }

    fun onCategorySelected(category: String?) {
        _uiState.update { state ->
            val filtered = filterItems(state.items, state.searchQuery, category)
            state.copy(selectedCategory = category, filteredItems = filtered)
        }
    }

    private fun filterItems(
        items: List<com.ilhamzale.memorabilia.common.model.InventoryItem>,
        query: String,
        category: String?
    ): List<com.ilhamzale.memorabilia.common.model.InventoryItem> {
        return items.filter { item ->
            val matchesQuery = query.isEmpty() || 
                item.namaBarang.contains(query, ignoreCase = true) ||
                item.lokasiSimpan.contains(query, ignoreCase = true)
            
            val matchesCategory = category == null || item.idKategori == category
            
            matchesQuery && matchesCategory
        }
    }
    
    fun refresh() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, isRefreshing = true) }
            
            try {
                val currentUser = authRepository.getCurrentUser()
                if (currentUser != null) {
                    val items = inventoryRepository.getAllItems(currentUser.uid)
                    val categories = items.map { it.idKategori }.distinct()
                    
                    _uiState.update { state ->
                        val filtered = filterItems(items, state.searchQuery, state.selectedCategory)
                        state.copy(
                            isLoading = false,
                            isRefreshing = false,
                            items = items,
                            filteredItems = filtered,
                            categories = categories
                        )
                    }
                } else {
                    _uiState.update { it.copy(isLoading = false, isRefreshing = false) }
                }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        isRefreshing = false,
                        error = e.message ?: "Terjadi kesalahan saat refresh"
                    ) 
                }
            }
        }
    }
}
