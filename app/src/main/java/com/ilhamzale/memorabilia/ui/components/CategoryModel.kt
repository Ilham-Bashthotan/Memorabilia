package com.ilhamzale.memorabilia.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Chair
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.outlined.Collections
import com.ilhamzale.memorabilia.common.model.Category
import com.ilhamzale.memorabilia.ui.theme.CategoryColors

object Categories {
    val Elektronik = Category("cat_1", "Elektronik", Icons.Default.Devices, CategoryColors.Elektronik)
    val Pakaian = Category("cat_2", "Pakaian", Icons.Default.Checkroom, CategoryColors.Pakaian)
    val Furniture = Category("cat_3", "Furniture", Icons.Default.Chair, CategoryColors.Furniture)
    val Kendaraan = Category("cat_4", "Kendaraan", Icons.Default.DirectionsCar, CategoryColors.Kendaraan)
    val Buku = Category("cat_5", "Buku", Icons.Default.MenuBook, CategoryColors.Buku)
    val Koleksi = Category("cat_6", "Koleksi", Icons.Outlined.Collections, CategoryColors.Koleksi)
    val Olahraga = Category("cat_7", "Olahraga", Icons.Default.FitnessCenter, CategoryColors.Olahraga)
    val Aksesoris = Category("cat_9", "Aksesoris", Icons.Default.Style, CategoryColors.Aksesoris)
    val Lainnya = Category("cat_8", "Lainnya", Icons.Default.Category, CategoryColors.Lainnya)

    val all = listOf(Elektronik, Pakaian, Furniture, Kendaraan, Buku, Koleksi, Olahraga, Aksesoris, Lainnya)
    
    fun getByName(name: String): Category {
        return all.find { it.name.equals(name, ignoreCase = true) } ?: Lainnya
    }
    
    fun getById(id: String): Category {
        return all.find { it.id == id } ?: Lainnya
    }
}
