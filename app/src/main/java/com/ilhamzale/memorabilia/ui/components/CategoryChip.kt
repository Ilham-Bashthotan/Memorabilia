package com.ilhamzale.memorabilia.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ilhamzale.memorabilia.common.model.Category
import com.ilhamzale.memorabilia.ui.theme.MemorabiliaTheme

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
