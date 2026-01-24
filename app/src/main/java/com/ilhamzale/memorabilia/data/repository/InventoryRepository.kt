package com.ilhamzale.memorabilia.data.repository

import com.ilhamzale.memorabilia.common.model.InventoryItem

interface InventoryRepository {
    suspend fun getAllItems(): List<InventoryItem>
    suspend fun getItemById(itemId: String): InventoryItem?
    suspend fun addItem(item: InventoryItem)
    suspend fun updateItem(item: InventoryItem)
    suspend fun deleteItem(itemId: String)
}

class InventoryRepositoryImpl : InventoryRepository {
    
    private val items = mutableListOf(
        InventoryItem(
            id = "item_001",
            namaBarang = "Macbook Pro M3",
            kategori = "Elektronik",
            lokasiSimpan = "Meja Kerja",
            hargaBeli = 25000000.0,
            kondisi = "Baik",
            deskripsi = "Laptop untuk development"
        ),
        InventoryItem(
            id = "item_002",
            namaBarang = "Mouse Logitech",
            kategori = "Aksesoris",
            lokasiSimpan = "Laci",
            hargaBeli = 500000.0,
            kondisi = "Baik"
        )
    )
    
    override suspend fun getAllItems(): List<InventoryItem> {
        return items.toList()
    }
    
    override suspend fun getItemById(itemId: String): InventoryItem? {
        return items.find { it.id == itemId }
    }

    override suspend fun addItem(item: InventoryItem) {
        items.add(item)
    }
    
    override suspend fun updateItem(item: InventoryItem) {
        val index = items.indexOfFirst { it.id == item.id }
        if (index != -1) {
            items[index] = item
        }
    }
    
    override suspend fun deleteItem(itemId: String) {
        items.removeAll { it.id == itemId }
    }
}