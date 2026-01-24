package com.ilhamzale.memorabilia.ui.items

import com.ilhamzale.memorabilia.common.model.InventoryItem

data class ItemsUiState(
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val items: List<InventoryItem> = emptyList(),
    val filteredItems: List<InventoryItem> = emptyList(),
    val searchQuery: String = "",
    val selectedCategory: String? = null,
    val categories: List<String> = emptyList(),
    val error: String? = null
)
