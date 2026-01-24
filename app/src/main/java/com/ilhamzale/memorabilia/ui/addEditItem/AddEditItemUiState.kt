package com.ilhamzale.memorabilia.ui.addEditItem

import com.ilhamzale.memorabilia.common.model.Category

data class AddEditItemUiState(
    val itemId: String? = null,
    val isEditMode: Boolean = false,
    val namaBarang: String = "",
    val selectedCategory: Category? = null,
    val hargaBeli: String = "",
    val tanggalBeli: Long = System.currentTimeMillis(),
    val tanggalBeliFormatted: String = "Pilih Tanggal",
    val lokasiSimpan: String = "",
    val kondisi: String = "Baik",
    val deskripsi: String = "",
    val imageUri: String? = null,
    val showDatePicker: Boolean = false,
    val isLoading: Boolean = false,
    val isSaveSuccess: Boolean = false,
    val errorMessage: String? = null
) {
    val isFormValid: Boolean
        get() = namaBarang.isNotBlank() &&
                selectedCategory != null &&
                hargaBeli.isNotBlank()

    val screenTitle: String
        get() = if (isEditMode) "Edit Barang" else "Tambah Barang"
}
