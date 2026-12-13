package com.example.tugasharian.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugasharian.data.TugasRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TugasViewModel : ViewModel() {
    private val repository = TugasRepository()
    private val _uiState = MutableStateFlow(TugasUiState())
    val uiState: StateFlow<TugasUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.muatAwal()
            repository.tugas.collect { daftar ->
                _uiState.update { it.copy(daftar = daftar, sedangMemuat = false) }
            }
        }
    }

    fun onEvent(event: TugasEvent) {
        when (event) {
            is TugasEvent.JudulBerubah ->
                _uiState.update { it.copy(judulInput = event.nilai, pesan = null) }
            is TugasEvent.DeskripsiBerubah ->
                _uiState.update { it.copy(deskripsiInput = event.nilai, pesan = null) }
            is TugasEvent.PrioritasBerubah ->
                _uiState.update { it.copy(prioritasInput = event.nilai, pesan = null) }
            TugasEvent.Simpan -> simpan()
            is TugasEvent.Hapus -> hapus(event.id)
        }
    }

    private fun simpan() {
        val sekarang = _uiState.value
        if (sekarang.judulInput.isBlank()) {
            _uiState.update { it.copy(pesan = "Judul tidak boleh kosong") }
            return
        }
        viewModelScope.launch {
            repository.tambah(
                sekarang.judulInput.trim(),
                sekarang.deskripsiInput.trim(),
                sekarang.prioritasInput
            )
            _uiState.update {
                it.copy(
                    judulInput = "",
                    deskripsiInput = "",
                    prioritasInput = "Sedang",
                    pesan = "Tugas tersimpan"
                )
            }
        }
    }

    private fun hapus(id: Int) {
        viewModelScope.launch { repository.hapus(id) }
    }
}