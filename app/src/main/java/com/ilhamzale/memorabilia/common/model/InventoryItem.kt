package com.ilhamzale.memorabilia.common.model

data class InventoryItem(
    val id: String = "",
    val userId: String = "",
    val namaBarang: String = "",
    val idKategori: String = "cat_8",
    val hargaBeli: Double = 0.0,
    val tanggalBeli: Long = System.currentTimeMillis(),
    val lokasiSimpan: String = "",
    val deskripsi: String? = null,
    val imageUrl: String? = null,
    val kondisi: String = "Baik",
    val warranty: Boolean = false,
    val warrantyExpiry: Long? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
