package com.ilhamzale.memorabilia.ui.items

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ilhamzale.memorabilia.ui.components.ItemCard
import com.ilhamzale.memorabilia.ui.theme.MemorabiliaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemsScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Daftar Barang") },
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { /* Navigate Add */ }) {
                Icon(Icons.Default.Add, null)
            }
        }
    ) { p ->
        Column(modifier = Modifier.padding(p)) {
            // Search Bar
            OutlinedTextField(
                value = "", onValueChange = {},
                placeholder = { Text("Cari barang...") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                shape = RoundedCornerShape(50)
            )

            // Filter Chips
            LazyRow(contentPadding = PaddingValues(horizontal = 16.dp)) {
                items(listOf("Semua", "Elektronik", "Pakaian", "Perabot")) { cat ->
                    FilterChip(
                        selected = cat == "Semua",
                        onClick = {},
                        label = { Text(cat) },
                        modifier = Modifier.padding(end = 8.dp)
                    )
                }
            }

            // Item List
            LazyColumn(contentPadding = PaddingValues(16.dp)) {
                items(5) { // Dummy data
                    ItemCard()
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewItemsScreen() {
    MemorabiliaTheme (darkTheme = false) {
        ItemsScreen()
    }
}