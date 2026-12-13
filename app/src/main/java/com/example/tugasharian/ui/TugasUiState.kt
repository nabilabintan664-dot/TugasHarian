package com.example.tugasharian.ui

import com.example.tugasharian.data.Tugas

data class TugasUiState(
    val daftar: List<Tugas> = emptyList(),
    val judulInput: String = "",
    val deskripsiInput: String = "",
    val prioritasInput: String = "Sedang",
    val sedangMemuat: Boolean = true,
    val pesan: String? = null
)