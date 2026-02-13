package com.ilhamzale.memorabilia.ui.itemDetail

import com.ilhamzale.memorabilia.common.model.InventoryItem

data class ItemDetailUiState(
    val isLoading: Boolean = false,
    val item: InventoryItem? = null,
    val isDeleteSuccess: Boolean = false,
    val showDeleteDialog: Boolean = false,
    val errorMessage: String? = null
)
