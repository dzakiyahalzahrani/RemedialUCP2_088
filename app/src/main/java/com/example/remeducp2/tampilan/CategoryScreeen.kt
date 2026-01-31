package com.example.remeducp2.tampilan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.remeducp2.viewmodel.LibraryViewModel

@Composable
fun CategoryScreen(viewModel: LibraryViewModel) {

    var categoryName by remember { mutableStateOf("") }
    var deleteId by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "Library Category Management",
            style = MaterialTheme.typography.titleLarge
        )

        // INPUT TAMBAH
        OutlinedTextField(
            value = categoryName,
            onValueChange = { categoryName = it },
            label = { Text("Nama Kategori") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                viewModel.addCategory(categoryName)
                categoryName = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tambah Kategori")
        }

        Divider()

        // INPUT HAPUS
        OutlinedTextField(
            value = deleteId,
            onValueChange = { deleteId = it },
            label = { Text("ID Kategori yang dihapus") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                deleteId.toIntOrNull()?.let {
                    viewModel.deleteCategory(it)
                }
                deleteId = ""
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.error
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Hapus Kategori")
        }
    }
}