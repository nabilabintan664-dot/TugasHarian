package com.example.tugasharian.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TugasRepository {
    private val data = mutableListOf<Tugas>()
    private var idBerikutnya = 1

    private val _tugas = MutableStateFlow<List<Tugas>>(emptyList())
    val tugas: StateFlow<List<Tugas>> = _tugas.asStateFlow()

    suspend fun muatAwal() {
        delay(600)
        _tugas.value = data.toList()
    }

    suspend fun tambah(judul: String, deskripsi: String, prioritas: String) {
        delay(300)
        data.add(Tugas(idBerikutnya++, judul, deskripsi, prioritas))
        _tugas.value = data.toList()
    }

    suspend fun hapus(id: Int) {
        delay(200)
        data.removeAll { it.id == id }
        _tugas.value = data.toList()
    }
}