package com.example.tugasharian.ui

sealed interface TugasEvent {
    data class JudulBerubah(val nilai: String) : TugasEvent
    data class DeskripsiBerubah(val nilai: String) : TugasEvent
    data class PrioritasBerubah(val nilai: String) : TugasEvent
    data object Simpan : TugasEvent
    data class Hapus(val id: Int) : TugasEvent
}