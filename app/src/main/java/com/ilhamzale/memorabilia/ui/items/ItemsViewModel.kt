package com.ilhamzale.memorabilia.ui.items

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ilhamzale.memorabilia.data.repository.InventoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ItemsViewModel(
    private val inventoryRepository: InventoryRepository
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
                val items = inventoryRepository.getAllItems()
                val categories = items.map { it.kategori }.distinct()
                
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        items = items,
                        filteredItems = items,
                        categories = categories
                    )
                }
            } catch (e: Exception) {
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
            
            val matchesCategory = category == null || item.kategori == category
            
            matchesQuery && matchesCategory
        }
    }
    
    fun refresh() {
        loadItems()
    }
}
