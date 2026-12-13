package com.example.tugasharian.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun TugasScreen(viewModel: TugasViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    TugasContent(state = state, onEvent = viewModel::onEvent)
}

@Composable
fun TugasContent(state: TugasUiState, onEvent: (TugasEvent) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Tugas Harian", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = state.judulInput,
            onValueChange = { onEvent(TugasEvent.JudulBerubah(it)) },
            label = { Text("Judul") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = state.deskripsiInput,
            onValueChange = { onEvent(TugasEvent.DeskripsiBerubah(it)) },
            label = { Text("Deskripsi") },
            minLines = 2,
            modifier = Modifier.fillMaxWidth()
        )

        Text("Prioritas")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Rendah", "Sedang", "Tinggi").forEach { pilihan ->
                FilterChip(
                    selected = state.prioritasInput == pilihan,
                    onClick = { onEvent(TugasEvent.PrioritasBerubah(pilihan)) },
                    label = { Text(pilihan) }
                )
            }
        }

        Button(
            onClick = { onEvent(TugasEvent.Simpan) },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Simpan") }

        state.pesan?.let { pesan ->
            Text(
                pesan,
                color = if (pesan.contains("kosong")) MaterialTheme.colorScheme.error
                else MaterialTheme.colorScheme.primary
            )
        }

        when {
            state.sedangMemuat -> CircularProgressIndicator()
            state.daftar.isEmpty() -> Text("Belum ada tugas.")
            else -> state.daftar.forEach { tugas ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(tugas.judul, fontWeight = FontWeight.SemiBold)
                            if (tugas.deskripsi.isNotBlank()) Text(tugas.deskripsi)
                            Text("Prioritas: ${tugas.prioritas}")
                        }
                        TextButton(onClick = { onEvent(TugasEvent.Hapus(tugas.id)) }) {
                            Text("Hapus")
                        }
                    }
                }
            }
        }
    }
}