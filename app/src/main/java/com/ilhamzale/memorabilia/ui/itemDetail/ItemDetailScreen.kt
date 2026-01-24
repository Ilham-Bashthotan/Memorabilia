package com.ilhamzale.memorabilia.ui.itemDetail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.ilhamzale.memorabilia.ui.components.DetailRow
import com.ilhamzale.memorabilia.ui.theme.MemorabiliaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemDetailScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Detail Barang")
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { p ->
        Column(
            modifier = Modifier
                .padding(p)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            AsyncImage(
                model = "https://placeholder.com/image",
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f),
                contentScale = ContentScale.Crop
            )

            Column(modifier = Modifier.padding(16.dp)) {
                Text("Macbook Pro M3", style = MaterialTheme.typography.headlineMedium)
                AssistChip(
                    onClick = {},
                    label = { Text("Elektronik") },
                    leadingIcon = { Icon(Icons.Default.Category, contentDescription = null) }
                )

                Spacer(modifier = Modifier.height(16.dp))

                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        // Asumsi composable DetailRow sudah didefinisikan sebelumnya
                        DetailRow(Icons.Default.AttachMoney, "Harga Beli", "Rp 25.000.000")
                        DetailRow(Icons.Default.CalendarToday, "Tanggal", "12 Jan 2026")
                        DetailRow(Icons.Default.Place, "Lokasi", "Lemari Kerja")
                        DetailRow(Icons.Default.CheckCircle, "Kondisi", "Baik")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text("Catatan", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Barang inventaris kantor, garansi masih aktif sampai 2027. oi oifjeoij foejf ioe fjoiejf oiejf oia eoifjaeoi fjoeaijf oieasj foiaejf oiaejoif jaeoifj oia fjoiajf oiajf oiaj foiaejo fia ejoif djaeoifj oiaej fdioaejfdoiaejfioaeji fjeaoifjeojfoebhgue gonrsjkfndl jnvgisrdhguiesr hgljkvnzfdiu vnhdsfnvjkern gjierij gri jir oifr oijfoisr jfoisj oifjr",
                    style = MaterialTheme.typography.bodyMedium
                )

                // Spacer agar ada jarak antara teks catatan dan tombol
                Spacer(modifier = Modifier.height(24.dp))

                // Tombol Edit (Primary)
                Button(
                    onClick = { /* Handle Edit */ },
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Icon(Icons.Default.Edit, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Edit Barang")
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Tombol Hapus (Outlined Error)
                OutlinedButton(
                    onClick = { /* Handle Delete */ },
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    ),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.error
                    )
                ) {
                    Icon(Icons.Default.Delete, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Hapus Barang")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewItemDetailScreen() {
    MemorabiliaTheme (darkTheme = false) {
        ItemDetailScreen(
            onBack = {}
        )
    }
}
