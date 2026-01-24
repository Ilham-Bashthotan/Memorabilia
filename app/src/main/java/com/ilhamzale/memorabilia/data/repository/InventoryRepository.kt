package com.ilhamzale.memorabilia.data.repository

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.ilhamzale.memorabilia.common.model.InventoryItem
import kotlinx.coroutines.tasks.await

interface InventoryRepository {
    suspend fun getAllItems(userId: String): List<InventoryItem>
    suspend fun getItemById(itemId: String): InventoryItem?
    suspend fun addItem(item: InventoryItem): Result<InventoryItem>
    suspend fun updateItem(item: InventoryItem): Result<InventoryItem>
    suspend fun deleteItem(itemId: String): Result<Unit>
}

class InventoryRepositoryImpl(
    private val firestore: FirebaseFirestore
) : InventoryRepository {

    private val itemsCollection = firestore.collection("items")

    override suspend fun getAllItems(userId: String): List<InventoryItem> {
        return try {
            Log.d("InventoryRepo", "Fetching items for userId: $userId")
            
            val snapshot = itemsCollection
                .whereEqualTo("userId", userId)
                .get()
                .await()

            Log.d("InventoryRepo", "Found ${snapshot.documents.size} documents")

            val items = snapshot.documents.mapNotNull { doc ->
                doc.toObject(InventoryItem::class.java)?.copy(id = doc.id)
            }
            
            // Sort by createdAt descending on client side
            items.sortedByDescending { it.createdAt }
        } catch (e: Exception) {
            Log.e("InventoryRepo", "Error fetching items: ${e.message}", e)
            emptyList()
        }
    }

    override suspend fun getItemById(itemId: String): InventoryItem? {
        return try {
            val doc = itemsCollection.document(itemId).get().await()
            doc.toObject(InventoryItem::class.java)?.copy(id = doc.id)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun addItem(item: InventoryItem): Result<InventoryItem> {
        return try {
            Log.d("InventoryRepo", "Adding item: ${item.namaBarang} for userId: ${item.userId}")
            
            val docRef = itemsCollection.document()
            val newItem = item.copy(
                id = docRef.id,
                createdAt = System.currentTimeMillis(),
                updatedAt = System.currentTimeMillis()
            )
            docRef.set(newItem).await()
            
            Log.d("InventoryRepo", "Item added successfully with id: ${docRef.id}")
            Result.success(newItem)
        } catch (e: Exception) {
            Log.e("InventoryRepo", "Error adding item: ${e.message}", e)
            Result.failure(e)
        }
    }

    override suspend fun updateItem(item: InventoryItem): Result<InventoryItem> {
        return try {
            val updatedItem = item.copy(updatedAt = System.currentTimeMillis())
            itemsCollection.document(item.id).set(updatedItem).await()
            Result.success(updatedItem)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteItem(itemId: String): Result<Unit> {
        return try {
            itemsCollection.document(itemId).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}