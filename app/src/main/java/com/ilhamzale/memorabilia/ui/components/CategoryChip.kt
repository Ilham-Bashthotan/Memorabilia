package com.ilhamzale.memorabilia.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.Chair
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.outlined.Collections
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ilhamzale.memorabilia.ui.theme.CategoryColors
import com.ilhamzale.memorabilia.ui.theme.MemorabiliaTheme

/**
 * Category data class containing all category information
 */
data class Category(
    val id: String,
    val name: String,
    val icon: ImageVector,
    val color: Color
)

/**
 * Predefined categories with their respective icons and colors
 */
object Categories {
    val Elektronik = Category("cat_1", "Elektronik", Icons.Default.Devices, CategoryColors.Elektronik)
    val Pakaian = Category("cat_2", "Pakaian", Icons.Default.Checkroom, CategoryColors.Pakaian)
    val Furniture = Category("cat_3", "Furniture", Icons.Default.Chair, CategoryColors.Furniture)
    val Kendaraan = Category("cat_4", "Kendaraan", Icons.Default.DirectionsCar, CategoryColors.Kendaraan)
    val Buku = Category("cat_5", "Buku", Icons.Default.MenuBook, CategoryColors.Buku)
    val Koleksi = Category("cat_6", "Koleksi", Icons.Outlined.Collections, CategoryColors.Koleksi)
    val Olahraga = Category("cat_7", "Olahraga", Icons.Default.FitnessCenter, CategoryColors.Olahraga)
    val Lainnya = Category("cat_8", "Lainnya", Icons.Default.Category, CategoryColors.Lainnya)

    val all = listOf(Elektronik, Pakaian, Furniture, Kendaraan, Buku, Koleksi, Olahraga, Lainnya)
    
    fun getByName(name: String): Category {
        return all.find { it.name.equals(name, ignoreCase = true) } ?: Lainnya
    }
    
    fun getById(id: String): Category {
        return all.find { it.id == id } ?: Lainnya
    }
}

/**
 * Modern capsule-shaped category chip component
 */
@Composable
fun CategoryChip(
    category: Category,
    modifier: Modifier = Modifier,
    isSelected: Boolean = false,
    showIcon: Boolean = true,
    onClick: (() -> Unit)? = null
) {
    val backgroundColor = if (isSelected) {
        category.color
    } else {
        category.color.copy(alpha = 0.15f)
    }
    
    val contentColor = if (isSelected) {
        Color.White
    } else {
        category.color
    }

    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(backgroundColor)
            .then(
                if (onClick != null) {
                    Modifier.clickable { onClick() }
                } else {
                    Modifier
                }
            )
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        if (showIcon) {
            Icon(
                imageVector = category.icon,
                contentDescription = category.name,
                tint = contentColor,
                modifier = Modifier.size(16.dp)
            )
        }
        Text(
            text = category.name,
            style = MaterialTheme.typography.labelMedium,
            color = contentColor
        )
    }
}

/**
 * Compact category chip for smaller spaces (e.g., item cards)
 */
@Composable
fun CategoryChipSmall(
    category: Category,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(category.color.copy(alpha = 0.15f))
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = category.icon,
            contentDescription = category.name,
            tint = category.color,
            modifier = Modifier.size(12.dp)
        )
        Text(
            text = category.name,
            style = MaterialTheme.typography.labelSmall,
            color = category.color
        )
    }
}

/**
 * Category filter chip for filter sections
 */
@Composable
fun CategoryFilterChip(
    category: Category,
    isSelected: Boolean,
    onSelect: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = if (isSelected) {
        category.color
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }
    
    val contentColor = if (isSelected) {
        Color.White
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(backgroundColor)
            .clickable { onSelect(!isSelected) }
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = category.icon,
            contentDescription = category.name,
            tint = contentColor,
            modifier = Modifier.size(18.dp)
        )
        Text(
            text = category.name,
            style = MaterialTheme.typography.labelLarge,
            color = contentColor
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCategoryChips() {
    MemorabiliaTheme(darkTheme = false) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CategoryChip(category = Categories.Elektronik)
            CategoryChip(category = Categories.Pakaian, isSelected = true)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCategoryChipsDark() {
    MemorabiliaTheme(darkTheme = true) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CategoryChip(category = Categories.Elektronik)
            CategoryChip(category = Categories.Pakaian, isSelected = true)
        }
    }
}
