package com.ilhamzale.memorabilia.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ilhamzale.memorabilia.data.repository.InventoryRepository
import com.ilhamzale.memorabilia.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val inventoryRepository: InventoryRepository,
    private val userRepository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadHomeData()
    }

    fun loadHomeData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            try {
                // Load user data
                val user = userRepository.getCurrentUser()
                
                if (user == null) {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = "Silakan login terlebih dahulu"
                        )
                    }
                    return@launch
                }
                
                // Load inventory data for current user
                val items = inventoryRepository.getAllItems(user.uid)
                
                // Calculate stats
                val totalValue = items.sumOf { it.hargaBeli }
                val categoryStats = items.groupBy { it.idKategori }
                    .mapValues { it.value.size }
                val recentItems = items.sortedByDescending { it.hargaBeli }.take(10)
                
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        userName = user.displayName.ifBlank { "User" },
                        totalItems = items.size,
                        totalValue = totalValue,
                        recentItems = recentItems,
                        categoryStats = categoryStats
                    )
                }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        isRefreshing = false,
                        error = e.message ?: "Terjadi kesalahan"
                    )
                }
            }
        }
    }
    
    fun refresh() {
        viewModelScope.launch {
            _uiState.update { it.copy(isRefreshing = true) }
            
            try {
                val user = userRepository.getCurrentUser()
                
                if (user != null) {
                    val items = inventoryRepository.getAllItems(user.uid)
                    val totalValue = items.sumOf { it.hargaBeli }
                    val categoryStats = items.groupBy { it.idKategori }
                        .mapValues { it.value.size }
                    val recentItems = items.sortedByDescending { it.hargaBeli }.take(10)
                    
                    _uiState.update { 
                        it.copy(
                            isRefreshing = false,
                            userName = user.displayName.ifBlank { "User" },
                            totalItems = items.size,
                            totalValue = totalValue,
                            recentItems = recentItems,
                            categoryStats = categoryStats
                        )
                    }
                } else {
                    _uiState.update { it.copy(isRefreshing = false) }
                }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        isRefreshing = false,
                        error = e.message ?: "Terjadi kesalahan saat refresh"
                    ) 
                }
            }
        }
    }
}
