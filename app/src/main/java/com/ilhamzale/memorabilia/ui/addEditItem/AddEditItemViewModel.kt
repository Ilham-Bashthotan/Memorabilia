package com.ilhamzale.memorabilia.ui.addEditItem

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ilhamzale.memorabilia.common.model.Category
import com.ilhamzale.memorabilia.common.model.InventoryItem
import com.ilhamzale.memorabilia.data.repository.InventoryRepository
import com.ilhamzale.memorabilia.ui.components.Categories
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class AddEditItemViewModel(
    private val inventoryRepository: InventoryRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddEditItemUiState())
    val uiState: StateFlow<AddEditItemUiState> = _uiState.asStateFlow()

    private val dateFormatter = SimpleDateFormat("dd/MM/yyyy", Locale("id", "ID"))

    fun loadItem(itemId: String?) {
        if (itemId == null || itemId == "new") return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            try {
                val item = inventoryRepository.getItemById(itemId)
                if (item != null) {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isEditMode = true,
                            itemId = itemId,
                            namaBarang = item.namaBarang,
                            selectedCategory = Categories.all.find { cat -> cat.name == item.kategori },
                            hargaBeli = item.hargaBeli.toLong().toString(),
                            tanggalBeli = item.tanggalBeli,
                            tanggalBeliFormatted = dateFormatter.format(Date(item.tanggalBeli)),
                            lokasiSimpan = item.lokasiSimpan,
                            kondisi = item.kondisi,
                            deskripsi = item.deskripsi ?: ""
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = "Barang tidak ditemukan"
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "Gagal memuat data"
                    )
                }
            }
        }
    }

    fun onNamaBarangChange(nama: String) {
        _uiState.update { it.copy(namaBarang = nama, errorMessage = null) }
    }

    fun onCategorySelect(category: Category?) {
        _uiState.update { it.copy(selectedCategory = category, errorMessage = null) }
    }

    fun onHargaBeliChange(harga: String) {
        // Only allow numeric input
        val filteredHarga = harga.filter { it.isDigit() }
        _uiState.update { it.copy(hargaBeli = filteredHarga, errorMessage = null) }
    }

    fun onTanggalBeliSelect(timestamp: Long) {
        val formattedDate = dateFormatter.format(Date(timestamp))
        _uiState.update {
            it.copy(
                tanggalBeli = timestamp,
                tanggalBeliFormatted = formattedDate,
                showDatePicker = false,
                errorMessage = null
            )
        }
    }

    fun showDatePicker() {
        _uiState.update { it.copy(showDatePicker = true) }
    }

    fun hideDatePicker() {
        _uiState.update { it.copy(showDatePicker = false) }
    }

    fun onLokasiSimpanChange(lokasi: String) {
        _uiState.update { it.copy(lokasiSimpan = lokasi, errorMessage = null) }
    }

    fun onKondisiChange(kondisi: String) {
        _uiState.update { it.copy(kondisi = kondisi, errorMessage = null) }
    }

    fun onDeskripsiChange(deskripsi: String) {
        _uiState.update { it.copy(deskripsi = deskripsi, errorMessage = null) }
    }

    fun onImageSelect(uri: String?) {
        _uiState.update { it.copy(imageUri = uri, errorMessage = null) }
    }

    fun saveItem() {
        val currentState = _uiState.value

        if (!currentState.isFormValid) {
            val errorMsg = when {
                currentState.namaBarang.isBlank() -> "Nama barang harus diisi"
                currentState.selectedCategory == null -> "Pilih kategori barang"
                currentState.hargaBeli.isBlank() -> "Harga beli harus diisi"
                else -> "Form tidak valid"
            }
            _uiState.update { it.copy(errorMessage = errorMsg) }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            try {
                val item = InventoryItem(
                    id = currentState.itemId ?: UUID.randomUUID().toString(),
                    namaBarang = currentState.namaBarang,
                    kategori = currentState.selectedCategory?.name ?: "Lainnya",
                    hargaBeli = currentState.hargaBeli.toDoubleOrNull() ?: 0.0,
                    tanggalBeli = currentState.tanggalBeli,
                    lokasiSimpan = currentState.lokasiSimpan,
                    kondisi = currentState.kondisi,
                    deskripsi = currentState.deskripsi.ifBlank { null },
                    imageUrl = currentState.imageUri
                )

                if (currentState.isEditMode) {
                    inventoryRepository.updateItem(item)
                } else {
                    inventoryRepository.addItem(item)
                }
                
                _uiState.update { it.copy(isLoading = false, isSaveSuccess = true) }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "Gagal menyimpan data"
                    )
                }
            }
        }
    }

    fun resetSaveState() {
        _uiState.update { it.copy(isSaveSuccess = false, errorMessage = null) }
    }
}
