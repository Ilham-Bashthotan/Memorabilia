package com.ilhamzale.memorabilia.ui.home

import com.ilhamzale.memorabilia.common.model.InventoryItem

data class HomeUiState(
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val userName: String = "",
    val totalItems: Int = 0,
    val totalValue: Double = 0.0,
    val recentItems: List<InventoryItem> = emptyList(),
    val categoryStats: Map<String, Int> = emptyMap(),
    val error: String? = null
)
